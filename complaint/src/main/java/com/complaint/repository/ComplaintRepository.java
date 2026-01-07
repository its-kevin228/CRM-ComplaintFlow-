package com.complaint.repository;

import com.complaint.model.Complaint;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplaintRepository extends MongoRepository<Complaint, String> {
    List<Complaint> findByClientId(String clientId);
    List<Complaint> findByAgentId(String agentId);
    List<Complaint> findByStatut(String statut);
    List<Complaint> findByCategorie(String categorie);
    List<Complaint> findByPriorite(String priorite);
}
