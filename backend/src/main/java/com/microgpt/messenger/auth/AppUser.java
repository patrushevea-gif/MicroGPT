package com.microgpt.messenger.auth;
import jakarta.persistence.*;@Entity public class AppUser { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(unique=true) public String email; public String passwordHash; }
