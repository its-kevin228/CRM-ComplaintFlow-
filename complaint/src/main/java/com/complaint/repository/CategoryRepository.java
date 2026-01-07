package com.complaint.repository;

import com.complaint.model.Category;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends MongoRepository<Category, String> {
    List<Category> findByActif(Boolean actif);
    Optional<Category> findByNom(String nom);
}
