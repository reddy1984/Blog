package com.blogsite.auth.controller;

import com.blogsite.auth.dto.RegisterRequest;
import com.blogsite.auth.model.User;
import com.blogsite.auth.repo.UserRepository;
import com.blogsite.auth.jwt.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class AuthController {
  private final UserRepository repo;
  private final JwtService jwt;

  public AuthController(UserRepository repo, JwtService jwt) {
    this.repo = repo; this.jwt = jwt;
  }

  @PostMapping("/api/v1.0/blogsite/user/register")
  public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
    if (repo.existsByUsernameOrEmail(req.getUsername(), req.getEmail())) {
      return ResponseEntity.badRequest().body("User already exists");
    }
    User u = new User();
    u.setUsername(req.getUsername());
    u.setEmail(req.getEmail());
    u.setPasswordHash(BCrypt.hashpw(req.getPassword(), BCrypt.gensalt()));
    repo.save(u);
    return ResponseEntity.ok("Registered");
  }

  @PostMapping("/auth/login")
  public ResponseEntity<?> login(@RequestParam String username, @RequestParam String password) {
    return repo.findByUsername(username)
      .filter(u -> BCrypt.checkpw(password, u.getPasswordHash()))
      .<ResponseEntity<?>>map(u -> ResponseEntity.ok(jwt.generate(u.getUsername())))
      .orElseGet(() -> ResponseEntity.status(401).body("Invalid credentials"));
  }

  @GetMapping("/auth/users/{username}")
  public ResponseEntity<?> getUser(@PathVariable String username) {
    return repo.findByUsername(username)
      .<ResponseEntity<?>>map(u -> ResponseEntity.ok(new UserView(u.getUsername(), u.getEmail())))
      .orElseGet(() -> ResponseEntity.notFound().build());
  }

  record UserView(String username, String email) {}
}
