package com.microgpt.messenger.message;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;
public interface EnvelopeRepo extends JpaRepository<EnvelopeMessage,Long>{ List<EnvelopeMessage> findByChatId(Long chatId); }
