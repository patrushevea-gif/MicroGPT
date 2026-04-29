package com.microgpt.messenger.security;
import com.microgpt.messenger.auth.*;import org.springframework.stereotype.Component;
@Component public class AuthSupport { private final JwtService jwt; private final AuthRepo users; public AuthSupport(JwtService jwt,AuthRepo users){this.jwt=jwt;this.users=users;}
  public AppUser current(String auth){String t=auth.replace("Bearer ",""); return users.findByEmail(jwt.extractEmail(t)).orElseThrow();}
}
