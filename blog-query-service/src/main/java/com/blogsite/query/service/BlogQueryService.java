package com.blogsite.query.service;

import com.blogsite.query.dto.BlogView;
import com.blogsite.query.model.BlogRead;
import com.blogsite.query.repo.BlogReadRepository;
import org.springframework.stereotype.Service;
import java.net.URI;
import java.net.http.*;
import java.time.Instant;
import java.util.List;

@Service
public class BlogQueryService {
  private final BlogReadRepository repo;
  private final HttpClient http = HttpClient.newHttpClient();

  public BlogQueryService(BlogReadRepository repo){ this.repo = repo; }

  public List<BlogView> byCategory(String category){
    return repo.findByCategoryIgnoreCase(category).stream().map(this::toView).toList();
  }

  public List<BlogView> byUser(String username){
    return repo.findByAuthorUsername(username).stream().map(this::toView).toList();
  }

  public List<BlogView> byCategoryAndRange(String category, Instant from, Instant to){
    return repo.findRange(category, from, to).stream().map(this::toView).toList();
  }

  private BlogView toView(BlogRead b){
    BlogView.Author author = fetchAuthor(b.getAuthorUsername());
    String preview = b.getArticle()==null?"":b.getArticle().substring(0, Math.min(240, b.getArticle().length())) + (b.getArticle()!=null && b.getArticle().length()>240?"…":"");
    return BlogView.builder()
      .id(b.getId())
      .blogName(b.getBlogName())
      .category(b.getCategory())
      .articlePreview(preview)
      .createdAt(b.getCreatedAt())
      .author(author)
      .build();
  }

  private BlogView.Author fetchAuthor(String username){
    try {
      HttpRequest req = HttpRequest.newBuilder()
        .uri(URI.create("http://localhost:8081/auth/users/" + username))
        .GET().build();
      HttpResponse<String> res = http.send(req, HttpResponse.BodyHandlers.ofString());
      if(res.statusCode()==200){
        String body = res.body();
        String u = body.replaceAll(".*\"username\"\s*:\s*\"([^\"]+)\".*", "$1");
        String e = body.replaceAll(".*\"email\"\s*:\s*\"([^\"]+)\".*", "$1");
        return BlogView.Author.builder().username(u).email(e).build();
      }
    } catch (Exception ignored) {}
    return BlogView.Author.builder().username(username).email("unknown").build();
  }
}
