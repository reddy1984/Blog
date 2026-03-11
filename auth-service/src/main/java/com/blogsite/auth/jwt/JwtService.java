package com.blogsite.auth.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.security.Key;
import java.util.Date;

@Service
public class JwtService {
  private final Key key;
  private final long exp;

  public JwtService(@Value("${jwt.secret}") String secret,
                    @Value("${jwt.expirationMs}") long exp) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.exp = exp;
  }

  public String generate(String username) {
    Date now = new Date();
    return Jwts.builder()
      .setSubject(username)
      .setIssuedAt(now)
      .setExpiration(new Date(now.getTime()+exp))
      .signWith(key, SignatureAlgorithm.HS256)
      .compact();
  }

  public String getUsername(String token) {
    return Jwts.parserBuilder().setSigningKey(key).build()
      .parseClaimsJws(token).getBody().getSubject();
  }
}
