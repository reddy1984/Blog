package com.blogsite.query.dto;

import lombok.*;
import java.time.Instant;

@Getter @Builder
public class BlogView {
  private Long id;
  private String blogName;
  private String category;
  private String articlePreview;
  private Instant createdAt;
  private Author author;

  @Getter @Builder
  public static class Author {
    private String username;
    private String email;
  }
}
