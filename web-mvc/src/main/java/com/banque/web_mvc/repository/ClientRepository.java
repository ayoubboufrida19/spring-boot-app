package com.banque.web_mvc.repository;

import com.banque.web_mvc.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

/**
 * Repository interface for Client entities.
 * Provides CRUD operations for clients using Spring Data JPA.
 */
@Component
public interface ClientRepository extends JpaRepository<Client, Long> {
}