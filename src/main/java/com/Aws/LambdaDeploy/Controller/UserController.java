package com.Aws.LambdaDeploy.Controller;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Aws.LambdaDeploy.Dto.UserRequest;
import com.Aws.LambdaDeploy.Dto.UserResponse;
import com.Aws.LambdaDeploy.Service.UserService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping
    public ResponseEntity<Map<String, Object>> getAllUsers() {
        List<UserResponse> users = userService.getAllUser();

        Map<String, Object> response = new HashMap<>();

        if (users == null || users.isEmpty()) {
            response.put("success", true);
            response.put("message", "No users found");
            response.put("count", 0);
            response.put("data", Collections.emptyList());
            return ResponseEntity.ok(response);
        }

        response.put("success", true);
        response.put("message", "Users fetched successfully");
        response.put("count", users.size());
        response.put("data", users);
        return ResponseEntity.ok(response);
    }

    // ─── GET BY ID ────────────────────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getUserById(@PathVariable Long id) {

        // Validate id
        if (id == null || id <= 0) {
            return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Invalid user ID. ID must be a positive number"
            );
        }

        UserResponse user = userService.getUserById(id);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "User fetched successfully");
        response.put("data", user);
        return ResponseEntity.ok(response);
    }

    // ─── CREATE ───────────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<Map<String, Object>> createUser(
            @Valid @RequestBody UserRequest request) {

        UserResponse createdUser = userService.createUser(request);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "User created successfully");
        response.put("data", createdUser);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ─── UPDATE ───────────────────────────────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequest request) {

        if (id == null || id <= 0) {
            return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Invalid user ID. ID must be a positive number"
            );
        }

        UserResponse updatedUser = userService.updateUser(id, request);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "User updated successfully");
        response.put("data", updatedUser);
        return ResponseEntity.ok(response);
    }

    // ─── DELETE ───────────────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable Long id) {

        if (id == null || id <= 0) {
            return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Invalid user ID. ID must be a positive number"
            );
        }

        userService.deleteUser(id);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "User deleted successfully");
        return ResponseEntity.ok(response);
    }

    // ─── Private Helper — builds a clean error response ──────────
    private ResponseEntity<Map<String, Object>> buildErrorResponse(
            HttpStatus status, String message) {

        Map<String, Object> error = new HashMap<>();
        error.put("success", false);
        error.put("message", message);
        error.put("data", null);
        return ResponseEntity.status(status).body(error);
    }

}
