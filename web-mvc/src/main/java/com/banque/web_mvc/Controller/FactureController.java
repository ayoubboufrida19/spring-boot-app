package com.banque.web_mvc.Controller;

import com.banque.web_mvc.entities.Facture;
import com.banque.web_mvc.service.FactureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Controller for managing invoices in the facturation system.
 * Handles CRUD operations for invoices through both REST API and web pages.
 */
@RestController
@RequestMapping("/factures")
public class FactureController {

    @Autowired
    private FactureService factureService;

    /**
     * Returns a list of all invoices as JSON (REST API endpoint)
     * @return List of all invoices
     */
    @GetMapping(produces = "application/json")
    @ResponseBody
    public List<Facture> getAllFactures() {
        return factureService.getAllFactures();
    }

    /**
     * Displays a web page with a list of all invoices
     * @param model Model to pass data to the view
     * @return View name for the invoices page
     */
    @GetMapping(produces = "text/html")
    public String getAllFacturesPage(Model model) {
        model.addAttribute("factures", factureService.getAllFactures());
        return "factures"; // This will resolve to factures.html template
    }

    /**
     * Creates a new invoice for a specific client
     * @param clientId ID of the client to create invoice for
     * @param facture Invoice object to create
     * @return Created invoice
     */
    @PostMapping("/{clientId}")
    @ResponseBody
    public Facture createFacture(@PathVariable Long clientId, @RequestBody Facture facture) {
        return factureService.createFacture(clientId, facture);
    }

    /**
     * Gets a specific invoice by ID
     * @param id Invoice ID
     * @return Invoice if found, 404 if not found
     */
    @GetMapping("/{id}")
    @ResponseBody
    public Facture getFacture(@PathVariable Long id) {
        Optional<Facture> facture = factureService.getFacture(id);
        if (facture.isPresent()) {
            return facture.get();
        } else {
            throw new RuntimeException("Facture not found with id: " + id);
        }
    }

    /**
     * Exports invoice data as JSON
     * @param id Invoice ID
     * @return JSON representation of the invoice
     */
    @GetMapping("/{id}/export")
    @ResponseBody
    public Map<String, Object> exportFacture(@PathVariable Long id) {
        Optional<Facture> facture = factureService.getFacture(id);
        if (facture.isPresent()) {
            Facture f = facture.get();
            Map<String, Object> factureJson = new HashMap<>();
            factureJson.put("id", f.getId());
            factureJson.put("date", f.getDate());
            factureJson.put("client", f.getClient().getNom());
            factureJson.put("totalHT", f.getTotalHT());
            factureJson.put("totalTVA", f.getTotalTVA());
            factureJson.put("totalTTC", f.getTotalTTC());
            factureJson.put("lignes", f.getLignes());
            return factureJson;
        } else {
            throw new RuntimeException("Facture not found with id: " + id);
        }
    }
}
