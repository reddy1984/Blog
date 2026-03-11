package com.blogsite.query.controller;

import com.blogsite.query.dto.BlogView;
import com.blogsite.query.service.BlogQueryService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1.0/blogsite")
@CrossOrigin(origins = "http://localhost:3000")
public class BlogQueryController {
  private final BlogQueryService svc;
  public BlogQueryController(BlogQueryService svc){ this.svc = svc; }

  @GetMapping("/blogs/info/{category}")
  public List<BlogView> info(@PathVariable String category){ return svc.byCategory(category); }

  @GetMapping("/user/getall")
  public List<BlogView> allByUser(@RequestHeader("X-Username") String username){ return svc.byUser(username); }

  @GetMapping("/blogs/get/{category}/{from}/{to}")
  public List<BlogView> getRange(@PathVariable String category,
     @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant from,
     @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant to){
    return svc.byCategoryAndRange(category, from, to);
  }
}
