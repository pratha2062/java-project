package com.codeWithProjects.ecom.Controller;

import com.codeWithProjects.ecom.Model.User;
import com.codeWithProjects.ecom.Service.AuthService;
import com.codeWithProjects.ecom.dto.LoginRequest;
import com.codeWithProjects.ecom.dto.LoginResponse;
import com.codeWithProjects.ecom.dto.RegisterRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            User user = authService.register(request);
            return ResponseEntity.ok("User registered successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            String token = authService.login(request);
            return ResponseEntity.ok(new LoginResponse(token, "USER", request.getUsername()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid username or password!");
        }
    }
}