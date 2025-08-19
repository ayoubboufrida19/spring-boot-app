package com.banque.web_mvc.repository;

import com.banque.web_mvc.entities.Facture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

/**
 * Repository interface for Facture entities.
 * Provides CRUD operations for invoices using Spring Data JPA.
 */
@Component
public interface FactureRepository extends JpaRepository<Facture, Long> {
}
