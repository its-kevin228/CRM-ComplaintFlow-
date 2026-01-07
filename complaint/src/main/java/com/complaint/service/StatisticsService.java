package com.complaint.service;

import com.complaint.model.Complaint;
import com.complaint.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StatisticsService {

    @Autowired
    private ComplaintRepository complaintRepository;

    public Map<String, Object> getOverviewStats() {
        Map<String, Object> stats = new HashMap<>();
        
        List<Complaint> allComplaints = complaintRepository.findAll();
        stats.put("totalPlaintes", allComplaints.size());
        
        long ouvertes = allComplaints.stream().filter(c -> 
            "OUVERTE".equals(c.getStatut()) || "EN_COURS".equals(c.getStatut())).count();
        stats.put("plaintesOuvertes", ouvertes);
        
        long resolues = allComplaints.stream().filter(c -> 
            "RESOLUE".equals(c.getStatut()) || "FERMEE".equals(c.getStatut())).count();
        stats.put("plaintesResolues", resolues);
        
        double tauxResolution = allComplaints.isEmpty() ? 0 : (resolues * 100.0) / allComplaints.size();
        stats.put("tauxResolution", Math.round(tauxResolution * 100.0) / 100.0);
        
        long enRetard = allComplaints.stream().filter(this::isOverdue).count();
        stats.put("plaintesEnRetard", enRetard);
        
        return stats;
    }

    public Map<String, Long> getStatsByStatus() {
        List<Complaint> allComplaints = complaintRepository.findAll();
        Map<String, Long> statusStats = new HashMap<>();
        
        statusStats.put("OUVERTE", allComplaints.stream().filter(c -> "OUVERTE".equals(c.getStatut())).count());
        statusStats.put("EN_COURS", allComplaints.stream().filter(c -> "EN_COURS".equals(c.getStatut())).count());
        statusStats.put("RESOLUE", allComplaints.stream().filter(c -> "RESOLUE".equals(c.getStatut())).count());
        statusStats.put("FERMEE", allComplaints.stream().filter(c -> "FERMEE".equals(c.getStatut())).count());
        statusStats.put("ESCALADEE", allComplaints.stream().filter(c -> "ESCALADEE".equals(c.getStatut())).count());
        
        return statusStats;
    }

    public Map<String, Long> getStatsByCategory() {
        List<Complaint> allComplaints = complaintRepository.findAll();
        Map<String, Long> categoryStats = new HashMap<>();
        
        allComplaints.forEach(complaint -> {
            String category = complaint.getCategorie() != null ? complaint.getCategorie() : "NON_DEFINI";
            categoryStats.put(category, categoryStats.getOrDefault(category, 0L) + 1);
        });
        
        return categoryStats;
    }

    public Map<String, Object> getStatsByAgent() {
        List<Complaint> allComplaints = complaintRepository.findAll();
        Map<String, Map<String, Object>> agentStats = new HashMap<>();
        
        allComplaints.stream()
            .filter(c -> c.getAgentId() != null)
            .forEach(complaint -> {
                String agentId = complaint.getAgentId();
                
                Map<String, Object> stats = agentStats.getOrDefault(agentId, new HashMap<>());
                stats.put("totalPlaintes", (Long) stats.getOrDefault("totalPlaintes", 0L) + 1);
                
                if ("RESOLUE".equals(complaint.getStatut()) || "FERMEE".equals(complaint.getStatut())) {
                    stats.put("plaintesResolues", (Long) stats.getOrDefault("plaintesResolues", 0L) + 1);
                }
                
                agentStats.put(agentId, stats);
            });
        
        Map<String, Object> result = new HashMap<>();
        result.put("agents", agentStats);
        return result;
    }

    public Map<String, Object> getResolutionTimeStats() {
        List<Complaint> resolvedComplaints = complaintRepository.findAll().stream()
            .filter(c -> c.getDateResolution() != null)
            .toList();
        
        if (resolvedComplaints.isEmpty()) {
            Map<String, Object> stats = new HashMap<>();
            stats.put("tempsMoyen", 0);
            stats.put("nombreResolues", 0);
            return stats;
        }
        
        double avgHours = resolvedComplaints.stream()
            .mapToLong(c -> Duration.between(c.getDateCreation(), c.getDateResolution()).toHours())
            .average()
            .orElse(0);
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("tempsMoyen", Math.round(avgHours * 100.0) / 100.0);
        stats.put("nombreResolues", resolvedComplaints.size());
        
        return stats;
    }

    private boolean isOverdue(Complaint complaint) {
        if (complaint.getDelaiSLA() == null || complaint.getDateCreation() == null) {
            return false;
        }
        
        if ("RESOLUE".equals(complaint.getStatut()) || "FERMEE".equals(complaint.getStatut())) {
            return false;
        }
        
        LocalDateTime deadline = complaint.getDateCreation().plusHours(complaint.getDelaiSLA());
        return LocalDateTime.now().isAfter(deadline);
    }
}
