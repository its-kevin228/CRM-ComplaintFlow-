package com.complaint.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
    
    private String auteurId;
    
    private String texte;
    
    private LocalDateTime date = LocalDateTime.now();
}
