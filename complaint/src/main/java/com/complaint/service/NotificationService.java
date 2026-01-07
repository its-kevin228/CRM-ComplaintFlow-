package com.complaint.service;

import com.complaint.model.Notification;
import com.complaint.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    public List<Notification> getUserNotifications(String utilisateurId) {
        return notificationRepository.findByUtilisateurIdOrderByDateCreationDesc(utilisateurId);
    }

    public List<Notification> getUnreadNotifications(String utilisateurId) {
        return notificationRepository.findByUtilisateurIdAndLuOrderByDateCreationDesc(utilisateurId, false);
    }

    public long countUnreadNotifications(String utilisateurId) {
        return notificationRepository.countByUtilisateurIdAndLu(utilisateurId, false);
    }

    public Notification markAsRead(String id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification non trouvée"));
        
        notification.setLu(true);
        return notificationRepository.save(notification);
    }

    public void createAssignmentNotification(String utilisateurId, String plainteId) {
        Notification notification = new Notification();
        notification.setUtilisateurId(utilisateurId);
        notification.setType("ASSIGNATION");
        notification.setMessage("Une nouvelle plainte vous a été assignée");
        notification.setPlainteId(plainteId);
        notification.setLu(false);
        notification.setDateCreation(LocalDateTime.now());
        
        notificationRepository.save(notification);
    }

    public void createSLAAlert(String utilisateurId, String plainteId) {
        Notification notification = new Notification();
        notification.setUtilisateurId(utilisateurId);
        notification.setType("ALERTE_SLA");
        notification.setMessage("Attention : Le délai SLA est dépassé pour une plainte");
        notification.setPlainteId(plainteId);
        notification.setLu(false);
        notification.setDateCreation(LocalDateTime.now());
        
        notificationRepository.save(notification);
    }

    public void createResolutionNotification(String utilisateurId, String plainteId) {
        Notification notification = new Notification();
        notification.setUtilisateurId(utilisateurId);
        notification.setType("RESOLUTION");
        notification.setMessage("Une plainte a été résolue");
        notification.setPlainteId(plainteId);
        notification.setLu(false);
        notification.setDateCreation(LocalDateTime.now());
        
        notificationRepository.save(notification);
    }
}
