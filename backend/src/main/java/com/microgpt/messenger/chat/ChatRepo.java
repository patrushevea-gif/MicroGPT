package com.microgpt.messenger.chat;import org.springframework.data.jpa.repository.JpaRepository;import java.util.Optional;
public interface ChatRepo extends JpaRepository<DirectChat,Long>{ Optional<DirectChat> findByUserAAndUserB(Long a,Long b); }
