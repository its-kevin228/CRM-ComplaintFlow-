package com.complaint.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "clients")
public class Client {
    
    @Id
    private String id;
    
    private String nom;
    
    private String contact;
    
    private String email;
    
    private String typeClient; // PARTICULIER, ENTREPRISE
    
    private LocalDateTime dateCreation = LocalDateTime.now();
}
