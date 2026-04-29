package com.microgpt.messenger.message;
import com.microgpt.messenger.chat.DirectChat;import jakarta.persistence.*;import java.time.Instant;
@Entity public class EnvelopeMessage { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @ManyToOne public DirectChat chat; public Long senderUserId; public String senderDeviceId; public String recipientDeviceId; @Lob public String envelopeCiphertext; @Lob public String headerJson; public Instant createdAt=Instant.now(); }
