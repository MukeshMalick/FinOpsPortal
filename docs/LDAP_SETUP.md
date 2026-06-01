# LDAP / Active Directory Integration

This file contains guidance to configure Spring Security LDAP authentication:

- Update `application.properties` with your AD server: `spring.ldap.urls`, `spring.ldap.base`, `spring.ldap.username`, `spring.ldap.password`.
- Configure `LdapAuthenticationProvider` in `SecurityConfig` to perform bind authentication and map AD groups to authorities.
- Use `LdapAuthoritiesPopulator` to map AD groups to application roles (ADMIN, OPS_USER, VIEWER).

Note: For secure production use, enable LDAPS and proper certificate validation.
