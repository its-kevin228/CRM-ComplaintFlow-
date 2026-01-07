package com.complaint.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "plaintes")
public class Complaint {
    
    @Id
    private String id;
    
    private String clientId;
    
    private String categorie; // TECHNIQUE, FINANCIERE, SERVICE, AUTRE
    
    private String description;
    
    private String statut = "OUVERTE"; // OUVERTE, EN_COURS, RESOLUE, FERMEE, ESCALADEE
    
    private String priorite; // FAIBLE, MOYENNE, HAUTE, CRITIQUE
    
    private String canal; // GUICHET, TELEPHONE, EMAIL
    
    private String agentId; // Agent assigné
    
    private LocalDateTime dateCreation = LocalDateTime.now();
    
    private LocalDateTime dateResolution;
    
    private Integer delaiSLA; // En heures
    
    private Long tempsRestant; // Calculé dynamiquement
    
    private List<Comment> commentaires = new ArrayList<>();
    
    private List<Attachment> piecesJointes = new ArrayList<>();
}
