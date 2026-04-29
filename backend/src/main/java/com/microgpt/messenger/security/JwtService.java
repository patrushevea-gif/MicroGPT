package com.microgpt.messenger.security;
import io.jsonwebtoken.*;import io.jsonwebtoken.security.Keys;import org.springframework.stereotype.Service;import java.nio.charset.StandardCharsets;import java.security.Key;import java.time.Instant;import java.util.Date;
@Service public class JwtService {
  private final Key key=Keys.hmacShaKeyFor("super-secret-change-me-super-secret-change-me".getBytes(StandardCharsets.UTF_8));
  public String generate(String email){return Jwts.builder().subject(email).issuedAt(Date.from(Instant.now())).expiration(Date.from(Instant.now().plusSeconds(86400))).signWith(key).compact();}
  public String extractEmail(String token){return Jwts.parser().verifyWith((javax.crypto.SecretKey) key).build().parseSignedClaims(token).getPayload().getSubject();}
}
