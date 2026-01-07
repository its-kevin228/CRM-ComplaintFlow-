package com.complaint.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Attachment {
    
    private String nom;
    
    private String url;
    
    private Long taille; // En bytes
}
