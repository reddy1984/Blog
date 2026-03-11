package com.blogsite.query.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Getter @Setter
public class BlogRead {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  private String blogName;
  private String category;
  @Lob private String article;
  private String authorUsername;
  private Instant createdAt;
}
