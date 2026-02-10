package com.example.Final_Project_backend.security;

import com.example.Final_Project_backend.entity.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class JwtTokenProvider {

  @Value("${app.jwtSecret:ThisIsASecretKeyThatIsAtLeast64BytesLongForHS512Algorithm!}")
  private String jwtSecret;

  @Value("${app.jwtExpirationMs:86400000}") // 1 day
  private int jwtExpirationMs;

  private SecretKey getSigningKey() {
    return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
  }

  public String generateToken(User user) {
    Date now = new Date();
    Date expiryDate = new Date(now.getTime() + jwtExpirationMs);

    // Convert roles to a String set
    Set<String> roles = user.getRoles()
      .stream()
      .map(role -> role.getName().name()) // RoleName enum to string
      .collect(Collectors.toSet());

    return Jwts.builder()
      .setSubject(user.getUsername())
      .claim("userId", user.getId())
      .claim("roles", roles)
      .claim("fullName", user.getFullName())
      .claim("email", user.getEmail())
      .setIssuedAt(now)
      .setExpiration(expiryDate)
      .signWith(getSigningKey(), SignatureAlgorithm.HS512)
      .compact();
  }

  public String getUsernameFromToken(String token) {
    return Jwts.parserBuilder()
      .setSigningKey(getSigningKey())
      .build()
      .parseClaimsJws(token)
      .getBody()
      .getSubject();
  }

  public Set<String> getRolesFromToken(String token) {
    Claims claims = Jwts.parserBuilder()
      .setSigningKey(getSigningKey())
      .build()
      .parseClaimsJws(token)
      .getBody();
    return claims.get("roles", Set.class);
  }

  public boolean validateToken(String token) {
    try {
      Jwts.parserBuilder()
        .setSigningKey(getSigningKey())
        .build()
        .parseClaimsJws(token);
      return true;
    } catch (JwtException | IllegalArgumentException e) {
      return false;
    }
  }
}
