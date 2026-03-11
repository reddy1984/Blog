package com.blogsite.command.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.Instant;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Table(name="blogs")
public class Blog {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(unique = true)
  @Size(min=20, message="Blog Name min 20 chars") @NotBlank
  private String blogName;

  @Size(min=20, message="Category min 20 chars") @NotBlank
  private String category;

  @Lob
  @Size(min=1000, message="Article min 1000 chars") @NotBlank
  private String article;

  @NotBlank private String authorUsername;

  private Instant createdAt = Instant.now();
}
