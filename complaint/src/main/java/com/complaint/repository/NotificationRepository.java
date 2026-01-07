package com.complaint.repository;

import com.complaint.model.Notification;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends MongoRepository<Notification, String> {
    List<Notification> findByUtilisateurIdOrderByDateCreationDesc(String utilisateurId);
    List<Notification> findByUtilisateurIdAndLuOrderByDateCreationDesc(String utilisateurId, Boolean lu);
    long countByUtilisateurIdAndLu(String utilisateurId, Boolean lu);
}
