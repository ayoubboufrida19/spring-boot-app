package com.banque.web_mvc.Controller;

import com.banque.web_mvc.entities.LigneFacture;
import com.banque.web_mvc.service.FactureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for managing invoice lines in the facturation system.
 * Handles CRUD operations for invoice lines through REST API.
 */
@RestController
@RequestMapping("/lignes-facture")
public class LigneFactureController {

    @Autowired
    private FactureService factureService;

    
    @PostMapping("/facture/{factureId}")
    public LigneFacture addLigneToFacture(@PathVariable Long factureId, @RequestBody LigneFacture ligneFacture) {
       return factureService.addLigneToFacture(factureId, ligneFacture);
}


    
    @PutMapping("/{id}")
    @ResponseBody
    public LigneFacture updateLigneFacture(@PathVariable Long id, @RequestBody LigneFacture ligneFacture) {
        
        return ligneFacture;
    }

    
    @DeleteMapping("/{id}")
    @ResponseBody
    public void removeLigneFacture(@PathVariable Long id) {
        
    }
}