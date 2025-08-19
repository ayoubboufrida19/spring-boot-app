package com.banque.web_mvc.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity class representing an invoice in the facturation system.
 * An invoice belongs to a client and contains multiple invoice lines.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Facture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    /**
     * The client associated with this invoice.
     */
    @ManyToOne
    @JsonIgnore
    private Client client;

    /**
     * List of invoice lines for this invoice.
     * CascadeType.ALL means that operations on the invoice will cascade to the lines.
     * orphanRemoval = true means that when a line is removed from the list, it will be deleted from the database.
     */
    @OneToMany(mappedBy = "facture", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("facture") // ignore la relation bidirectionnelle pour éviter boucle infinie
    private List<LigneFacture> lignes = new ArrayList<>();

    // Calculated fields
    private double totalHT;
    private double totalTVA;
    private double totalTTC;

    /**
     * Calculates the totals for this invoice based on its lines.
     */
    public void calculerTotaux() {
        this.totalHT = lignes.stream().mapToDouble(LigneFacture::getTotalHT).sum();
        this.totalTVA = lignes.stream().mapToDouble(LigneFacture::getTotalTVA).sum();
        this.totalTTC = lignes.stream().mapToDouble(LigneFacture::getTotalTTC).sum();
    }

    /**
     * Adds a new line to this invoice.
     * @param ligne The invoice line to add
     */
    public void addLigneFacture(LigneFacture ligne) {
        lignes.add(ligne);
        ligne.setFacture(this);
        calculerTotaux();
    }

    /**
     * Removes a line from this invoice.
     * @param ligne The invoice line to remove
     */
    public void removeLigneFacture(LigneFacture ligne) {
        lignes.remove(ligne);
        ligne.setFacture(null);
        calculerTotaux();
    }

    /**
     * Method called before persisting or updating the entity.
     * Ensures totals are calculated before saving.
     */
    @PrePersist
    @PreUpdate
    public void preSave() {
        calculerTotaux();
    }
}
