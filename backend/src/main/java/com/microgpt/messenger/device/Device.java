package com.microgpt.messenger.device;
import com.microgpt.messenger.auth.AppUser;import jakarta.persistence.*;
@Entity public class Device { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String deviceId; @ManyToOne public AppUser user; @Lob public String identityKey; @Lob public String signedPreKey; @Lob public String oneTimePreKey; }
