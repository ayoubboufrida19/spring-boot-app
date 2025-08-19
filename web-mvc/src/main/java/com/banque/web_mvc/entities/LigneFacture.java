package com.banque.web_mvc.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Entity class representing an invoice line in the facturation system.
 * An invoice line belongs to an invoice and contains details about a product or service.
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
public class LigneFacture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String description;
    private double prixUnitaireHt;
    private int quantite;
    private double tauxTva; // [0, 5.5, 10, 20]
    
    /*
      The invoice this line belongs to.
     */
    @ManyToOne
    @JoinColumn(name = "facture_id")
    private Facture facture;
    
    /*
     Default constructor required by JPA
     */
    public LigneFacture() {}
    
    /**
     the HT (before tax) total for this line.
      return HT total (quantity * unit price)
     */
    public double getTotalHT() {
        return quantite * prixUnitaireHt;
    }

    /**
    Calculates the VAT total for this line.
    return VAT total (HT total * VAT rate)
     */
    public double getTotalTVA() {
        return getTotalHT() * (tauxTva / 100);
    }

    /**
     Calculates the TTC (including tax) total for this line.
     return TTC total (HT total + VAT total)
     */
    public double getTotalTTC() {
        return getTotalHT() + getTotalTVA();
    }
}
