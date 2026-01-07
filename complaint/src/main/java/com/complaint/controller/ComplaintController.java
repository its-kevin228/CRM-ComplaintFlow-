package com.complaint.controller;

import com.complaint.model.Complaint;
import com.complaint.model.Comment;
import com.complaint.model.Attachment;
import com.complaint.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR', 'AGENT')")
    public ResponseEntity<List<Complaint>> getAllComplaints(@RequestParam(required = false) String statut,
                                                             @RequestParam(required = false) String categorie,
                                                             @RequestParam(required = false) String agentId) {
        if (statut != null && !statut.isEmpty()) {
            return ResponseEntity.ok(complaintService.getComplaintsByStatut(statut));
        } else if (categorie != null && !categorie.isEmpty()) {
            return ResponseEntity.ok(complaintService.getComplaintsByCategorie(categorie));
        } else if (agentId != null && !agentId.isEmpty()) {
            return ResponseEntity.ok(complaintService.getComplaintsByAgentId(agentId));
        }
        return ResponseEntity.ok(complaintService.getAllComplaints());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR', 'AGENT')")
    public ResponseEntity<?> getComplaintById(@PathVariable String id) {
        return complaintService.getComplaintById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR', 'AGENT')")
    public ResponseEntity<?> createComplaint(@RequestBody Complaint complaint) {
        try {
            Complaint createdComplaint = complaintService.createComplaint(complaint);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdComplaint);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR', 'AGENT')")
    public ResponseEntity<?> updateComplaint(@PathVariable String id, @RequestBody Complaint complaint) {
        try {
            Complaint updatedComplaint = complaintService.updateComplaint(id, complaint);
            return ResponseEntity.ok(updatedComplaint);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR', 'AGENT')")
    public ResponseEntity<?> updateComplaintStatus(@PathVariable String id, @RequestBody Map<String, String> payload) {
        try {
            String statut = payload.get("statut");
            Complaint updatedComplaint = complaintService.updateComplaintStatus(id, statut);
            return ResponseEntity.ok(updatedComplaint);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/assign")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR')")
    public ResponseEntity<?> assignComplaint(@PathVariable String id, @RequestBody Map<String, String> payload) {
        try {
            String agentId = payload.get("agentId");
            Complaint assignedComplaint = complaintService.assignComplaint(id, agentId);
            return ResponseEntity.ok(assignedComplaint);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/{id}/comments")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR', 'AGENT')")
    public ResponseEntity<?> addComment(@PathVariable String id, @RequestBody Comment comment) {
        try {
            Complaint updatedComplaint = complaintService.addComment(id, comment);
            return ResponseEntity.ok(updatedComplaint);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/{id}/attachments")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR', 'AGENT')")
    public ResponseEntity<?> addAttachment(@PathVariable String id, @RequestBody Attachment attachment) {
        try {
            Complaint updatedComplaint = complaintService.addAttachment(id, attachment);
            return ResponseEntity.ok(updatedComplaint);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteComplaint(@PathVariable String id) {
        try {
            complaintService.deleteComplaint(id);
            return ResponseEntity.ok("Plainte supprimée avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
