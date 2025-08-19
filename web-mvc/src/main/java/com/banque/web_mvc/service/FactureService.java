package com.banque.web_mvc.service;

import com.banque.web_mvc.entities.Client;
import com.banque.web_mvc.entities.Facture;
import com.banque.web_mvc.entities.LigneFacture;
import com.banque.web_mvc.repository.ClientRepository;
import com.banque.web_mvc.repository.FactureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import jakarta.transaction.Transactional;

/**
 * Service class for managing invoices in the facturation system.
 * Provides business logic for invoice operations.
 */
@Component
public class FactureService {
    
    @Autowired
    private FactureRepository factureRepository;
    
    @Autowired
    private ClientRepository clientRepository;

    
     
    public Facture createFacture(Long clientId, Facture facture) {
        Client client = clientRepository.findById(clientId) .orElseThrow(() -> new RuntimeException("Client non trouvé"));
               

        facture.setClient(client);

        if (facture.getLignes().isEmpty()) {
            throw new RuntimeException("La facture doit avoir au moins une ligne !");}




        facture.getLignes().forEach(l -> l.setFacture(facture));
        facture.calculerTotaux();
        return factureRepository.save(facture);
    }

    
    public List<Facture> getAllFactures() {
        return factureRepository.findAll();
    }
    @Transactional
    public LigneFacture addLigneToFacture(Long factureId, LigneFacture ligne) {
    // Récupère la facture depuis la base de données
        Facture facture = factureRepository.findById(factureId).orElseThrow(() -> new RuntimeException("Facture non trouvée"));
                     
        ligne.setFacture(facture);
        facture.getLignes().add(ligne);
        factureRepository.save(facture); // cascade = ALL va sauver la ligne
        return ligne;

    
    }

    public Optional<Facture> getFacture(Long id) {
        return factureRepository.findById(id);
    }
}
