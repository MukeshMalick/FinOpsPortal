package com.finopsportal.service;

import com.finopsportal.model.Role;
import com.finopsportal.model.User;
import com.finopsportal.repository.RoleRepository;
import com.finopsportal.repository.UserRepository;
import org.springframework.ldap.core.AttributesMapper;
import org.springframework.ldap.core.ContextMapper;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.stereotype.Service;

import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserSyncService {

    private final LdapTemplate ldapTemplate;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    private final java.util.Map<String, String> roleMapping;

    public UserSyncService(LdapTemplate ldapTemplate, UserRepository userRepository, RoleRepository roleRepository, org.springframework.core.env.Environment env) {
        this.ldapTemplate = ldapTemplate;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.roleMapping = parseRoleMapping(env.getProperty("app.ldap.role-mapping"));
    }

    private java.util.Map<String, String> parseRoleMapping(String prop) {
        java.util.Map<String, String> map = new java.util.HashMap<>();
        if (prop == null || prop.isBlank()) return map;
        String[] pairs = prop.split(",");
        for (String p : pairs) {
            String[] kv = p.split(":");
            if (kv.length == 2) map.put(kv[0].trim(), kv[1].trim());
        }
        return map;
    }

    public List<String> syncAllUsers() {
        // Search for users in LDAP. This is a simplified example and may need tuning for your AD layout.
        List<String> synced = new ArrayList<>();
        List<String> users = ldapTemplate.search("", "(objectClass=person)", (AttributesMapper<String>) attrs -> {
            Attribute a = attrs.get("uid");
            return a != null ? (String) a.get() : null;
        });

        for (String username : users) {
            if (username == null) continue;
            try {
                String userDn = getUserDn(username);
                List<String> groups = resolveGroups(userDn);
                User user = userRepository.findByUsername(username);
                if (user == null) {
                    user = new User();
                    user.setUsername(username);
                    user.setDisplayName(username);
                }

                // Map groups to application roles using configured mapping
                java.util.Set<Role> roleSet = new java.util.HashSet<>();
                for (String g : groups) {
                    String appRole = roleMapping.getOrDefault(g, null);
                    if (appRole == null) continue; // ignore unmapped groups
                    Role r = roleRepository.findByName(appRole);
                    if (r == null) {
                        r = new Role();
                        r.setName(appRole);
                        roleRepository.save(r);
                    }
                    roleSet.add(r);
                }
                user.setRoles(roleSet);
                userRepository.save(user);
                synced.add(username);
            } catch (Exception ex) {
                // continue on errors for resilience
            }
        }
        return synced;
    }

    private String getUserDn(String username) {
        List<String> dns = ldapTemplate.search("", "(uid=" + username + ")", (ContextMapper<String>) ctx -> {
            if (ctx instanceof org.springframework.ldap.core.DirContextAdapter) {
                return ((org.springframework.ldap.core.DirContextAdapter) ctx).getNameInNamespace();
            }
            return null;
        });
        return dns.isEmpty() ? null : dns.get(0);
    }

    private List<String> resolveGroups(String userDn) {
        if (userDn == null) return List.of();
        return ldapTemplate.search("", "(&(objectClass=groupOfNames)(member=" + userDn + "))", (AttributesMapper<String>) attrs -> {
            Attribute cn = attrs.get("cn");
            return cn != null ? (String) cn.get() : null;
        });
    }
}
