package com.blogsite.command.service;

import com.blogsite.command.model.Blog;
import com.blogsite.command.repo.BlogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BlogCommandService {
  private final BlogRepository repo;
  public BlogCommandService(BlogRepository repo){ this.repo = repo; }

  public Blog create(Blog b) { return repo.save(b); }

  @Transactional
  public void deleteByName(String blogName){ repo.deleteByBlogName(blogName); }

  public Blog update(Long id, Blog changes){
    return repo.findById(id).map(b -> {
      b.setArticle(changes.getArticle());
      b.setCategory(changes.getCategory());
      return repo.save(b);
    }).orElseThrow(() -> new IllegalArgumentException("Not found"));
  }
}
