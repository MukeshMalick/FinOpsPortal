package com.finopsportal.controller;

import com.finopsportal.model.User;
import com.finopsportal.repository.UserRepository;
import com.finopsportal.service.UserSyncService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserSyncService userSyncService;
    private final UserRepository userRepository;

    public AdminController(UserSyncService userSyncService, UserRepository userRepository) {
        this.userSyncService = userSyncService;
        this.userRepository = userRepository;
    }

    @PostMapping("/sync-ldap")
    public ResponseEntity<?> syncLdap() {
        List<String> synced = userSyncService.syncAllUsers();
        return ResponseEntity.ok(List.of("synced", synced.size()));
    }

    @GetMapping("/users")
    public ResponseEntity<?> listUsers() {
        List<User> users = userRepository.findAll();
        List<Object> out = users.stream().map(u -> {
            return java.util.Map.of("username", u.getUsername(), "roles", u.getRoles(), "banks", u.getBanks());
        }).collect(Collectors.toList());
        return ResponseEntity.ok(out);
    }
}
