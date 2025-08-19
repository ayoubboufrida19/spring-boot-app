package com.banque.web_mvc.repository;
import com.banque.web_mvc.entities.LigneFacture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;


/**
 * Repository interface for LigneFacture entities.
 * Provides CRUD operations for invoice lines using Spring Data JPA.
 */
@Component
public interface LigneFactureRepository extends JpaRepository<LigneFacture, Long> {
}
