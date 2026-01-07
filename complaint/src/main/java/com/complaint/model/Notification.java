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
@Document(collection = "notifications")
public class Notification {
    
    @Id
    private String id;
    
    private String utilisateurId;
    
    private String type; // ASSIGNATION, ALERTE_SLA, RESOLUTION
    
    private String message;
    
    private String plainteId;
    
    private Boolean lu = false;
    
    private LocalDateTime dateCreation = LocalDateTime.now();
}
