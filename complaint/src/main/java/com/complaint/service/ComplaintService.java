package com.complaint.service;

import com.complaint.model.Complaint;
import com.complaint.model.Comment;
import com.complaint.model.Attachment;
import com.complaint.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private NotificationService notificationService;

    public List<Complaint> getAllComplaints() {
        List<Complaint> complaints = complaintRepository.findAll();
        complaints.forEach(this::calculateRemainingTime);
        return complaints;
    }

    public Optional<Complaint> getComplaintById(String id) {
        Optional<Complaint> complaint = complaintRepository.findById(id);
        complaint.ifPresent(this::calculateRemainingTime);
        return complaint;
    }

    public List<Complaint> getComplaintsByClientId(String clientId) {
        List<Complaint> complaints = complaintRepository.findByClientId(clientId);
        complaints.forEach(this::calculateRemainingTime);
        return complaints;
    }

    public List<Complaint> getComplaintsByAgentId(String agentId) {
        List<Complaint> complaints = complaintRepository.findByAgentId(agentId);
        complaints.forEach(this::calculateRemainingTime);
        return complaints;
    }

    public List<Complaint> getComplaintsByStatut(String statut) {
        return complaintRepository.findByStatut(statut);
    }

    public List<Complaint> getComplaintsByCategorie(String categorie) {
        return complaintRepository.findByCategorie(categorie);
    }

    public Complaint createComplaint(Complaint complaint) {
        complaint.setDateCreation(LocalDateTime.now());
        complaint.setStatut("OUVERTE");
        return complaintRepository.save(complaint);
    }

    public Complaint updateComplaint(String id, Complaint complaintDetails) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plainte non trouvée avec l'id: " + id));

        complaint.setCategorie(complaintDetails.getCategorie());
        complaint.setDescription(complaintDetails.getDescription());
        complaint.setPriorite(complaintDetails.getPriorite());
        complaint.setCanal(complaintDetails.getCanal());

        return complaintRepository.save(complaint);
    }

    public Complaint assignComplaint(String id, String agentId) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plainte non trouvée avec l'id: " + id));

        complaint.setAgentId(agentId);
        complaint.setStatut("EN_COURS");
        
        Complaint savedComplaint = complaintRepository.save(complaint);
        
        // Créer notification d'assignation
        notificationService.createAssignmentNotification(agentId, id);
        
        return savedComplaint;
    }

    public Complaint updateComplaintStatus(String id, String statut) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plainte non trouvée avec l'id: " + id));

        String oldStatus = complaint.getStatut();
        complaint.setStatut(statut);
        
        if ("RESOLUE".equals(statut) || "FERMEE".equals(statut)) {
            complaint.setDateResolution(LocalDateTime.now());
            
            // Créer notification de résolution
            if (complaint.getAgentId() != null) {
                notificationService.createResolutionNotification(complaint.getAgentId(), id);
            }
        }

        return complaintRepository.save(complaint);
    }

    public Complaint addComment(String id, Comment comment) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plainte non trouvée avec l'id: " + id));

        comment.setDate(LocalDateTime.now());
        complaint.getCommentaires().add(comment);
        
        return complaintRepository.save(complaint);
    }

    public Complaint addAttachment(String id, Attachment attachment) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plainte non trouvée avec l'id: " + id));

        complaint.getPiecesJointes().add(attachment);
        
        return complaintRepository.save(complaint);
    }

    public void deleteComplaint(String id) {
        if (!complaintRepository.existsById(id)) {
            throw new RuntimeException("Plainte non trouvée avec l'id: " + id);
        }
        complaintRepository.deleteById(id);
    }

    private void calculateRemainingTime(Complaint complaint) {
        if (complaint.getDelaiSLA() != null && complaint.getDateCreation() != null 
                && !"RESOLUE".equals(complaint.getStatut()) && !"FERMEE".equals(complaint.getStatut())) {
            
            LocalDateTime deadline = complaint.getDateCreation().plusHours(complaint.getDelaiSLA());
            Duration duration = Duration.between(LocalDateTime.now(), deadline);
            complaint.setTempsRestant(duration.toHours());
            
            // Vérifier si SLA dépassé et créer alerte
            if (duration.isNegative() && !"ESCALADEE".equals(complaint.getStatut())) {
                if (complaint.getAgentId() != null) {
                    notificationService.createSLAAlert(complaint.getAgentId(), complaint.getId());
                }
            }
        }
    }
}
