package com.blogsite.query.repo;

import com.blogsite.query.model.BlogRead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.Instant;
import java.util.List;

public interface BlogReadRepository extends JpaRepository<BlogRead, Long> {
  List<BlogRead> findByCategoryIgnoreCase(String category);

  @Query("select b from BlogRead b where lower(b.category)=lower(?1) and b.createdAt between ?2 and ?3")
  List<BlogRead> findRange(String category, Instant from, Instant to);

  List<BlogRead> findByAuthorUsername(String authorUsername);
}
