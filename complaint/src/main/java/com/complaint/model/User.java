package com.complaint.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
public class User {
    
    @Id
    private String id;
    
    private String nom;
    
    @Indexed(unique = true)
    private String email;
    
    private String motDePasse;
    
    private String role; // ADMIN, AGENT, SUPERVISEUR
    
    private Boolean actif = true;
    
    private LocalDateTime dateCreation = LocalDateTime.now();
    
    private LocalDateTime derniereConnexion;
}
