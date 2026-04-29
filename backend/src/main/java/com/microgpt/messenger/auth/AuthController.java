package com.microgpt.messenger.auth;
import com.microgpt.messenger.security.JwtService;import org.springframework.http.*;import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
  private final AuthRepo repo; private final JwtService jwt; private final BCryptPasswordEncoder enc=new BCryptPasswordEncoder();
  public AuthController(AuthRepo repo, JwtService jwt){this.repo=repo;this.jwt=jwt;}
  @PostMapping("/register") public ResponseEntity<?> register(@RequestBody Map<String,String> b){ if(repo.findByEmail(b.get("email")).isPresent()) return ResponseEntity.status(409).build(); AppUser u=new AppUser();u.email=b.get("email");u.passwordHash=enc.encode(b.get("password"));repo.save(u); return ResponseEntity.ok(Map.of("token",jwt.generate(u.email))); }
  @PostMapping("/login") public ResponseEntity<?> login(@RequestBody Map<String,String> b){ var u=repo.findByEmail(b.get("email")); if(u.isEmpty()||!enc.matches(b.get("password"),u.get().passwordHash)) return ResponseEntity.status(401).build(); return ResponseEntity.ok(Map.of("token",jwt.generate(u.get().email))); }
}
