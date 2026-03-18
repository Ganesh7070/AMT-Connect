package com.tribe.set.controller;

import com.tribe.set.Entity.Role;
import com.tribe.set.dto.CreateuserRequest;
import com.tribe.set.dto.UserResponse;
import com.tribe.set.service.UsermanagementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserManagementController {

    @Autowired
    private UsermanagementService userService;

    // CREATE USER
    @PostMapping("/create")
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody CreateuserRequest request) {
        return ResponseEntity.ok(userService.createUser(request, request.getRequesterId()));
    }

    // GET ALL USERS
    @GetMapping("/all")
    public ResponseEntity<List<UserResponse>> getAllUsers(@RequestParam Long requesterId) {
        return ResponseEntity.ok(userService.getAllUsers(requesterId));
    }

    // GET USERS BY ROLE
    @GetMapping("/role/{role}")
    public ResponseEntity<List<UserResponse>> getUsersByRole(
            @PathVariable Role role,
            @RequestParam Long requesterId) {
        return ResponseEntity.ok(userService.getUsersByRole(role, requesterId));
    }

    // GET USER PROFILE
    @GetMapping("/profile/{id}")
    public ResponseEntity<UserResponse> getUserProfile(
            @PathVariable Long id,
            @RequestParam Long requesterId) {
        return ResponseEntity.ok(userService.getUserProfile(id, requesterId));
    }

    // TOGGLE USER STATUS
    @PatchMapping("/status/{id}")
    public ResponseEntity<UserResponse> toggleUserStatus(
            @PathVariable Long id,
            @RequestParam Long requesterId) {
        return ResponseEntity.ok(userService.toggleUserStatus(id, requesterId));
    }

    // UPDATE USER ROLE
    @PatchMapping("/role/{id}")
    public ResponseEntity<UserResponse> updateUserRole(
            @PathVariable Long id,
            @RequestParam Role newRole,
            @RequestParam Long requesterId) {
        return ResponseEntity.ok(userService.updateUserRole(id, newRole, requesterId));
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Long id,
            @RequestParam Long requesterId) {
        userService.deleteUser(id, requesterId);
        return ResponseEntity.noContent().build();
    }
}
