package com.blogsite.command.repo;

import com.blogsite.command.model.Blog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BlogRepository extends JpaRepository<Blog,Long> {
  Optional<Blog> findByBlogName(String blogName);
  void deleteByBlogName(String blogName);
  boolean existsByBlogName(String blogName);
}
