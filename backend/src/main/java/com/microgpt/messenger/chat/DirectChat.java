package com.microgpt.messenger.chat;
import jakarta.persistence.*;@Entity public class DirectChat { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long userA; public Long userB; }
