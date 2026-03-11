package com.blogsite.command.controller;

import com.blogsite.command.model.Blog;
import com.blogsite.command.service.BlogCommandService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;

@RestController
@RequestMapping("/api/v1.0/blogsite/user")
public class BlogCommandController {
  private final BlogCommandService svc;
  public BlogCommandController(BlogCommandService svc){ this.svc = svc; }

  @PostMapping("/blogs/add/{blogname}")
  public ResponseEntity<?> add(@PathVariable String blogname, @Valid @RequestBody Blog payload) {
    payload.setBlogName(blogname);
    payload.setCreatedAt(Instant.now());
    return ResponseEntity.ok(svc.create(payload));
  }

  @PutMapping("/blogs/update/{id}")
  public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Blog payload) {
    return ResponseEntity.ok(svc.update(id, payload));
  }

  @DeleteMapping("/delete/{blogname}")
  public ResponseEntity<?> delete(@PathVariable String blogname) {
    svc.deleteByName(blogname);
    return ResponseEntity.noContent().build();
  }
}
