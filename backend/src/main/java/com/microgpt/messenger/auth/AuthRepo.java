package com.microgpt.messenger.auth;import org.springframework.data.jpa.repository.JpaRepository;import java.util.Optional;
public interface AuthRepo extends JpaRepository<AppUser,Long>{ Optional<AppUser> findByEmail(String email); }
