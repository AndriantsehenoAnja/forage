package com.forage.Models;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "contenu_devis")
public class DevisContenuModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Relation avec la table principale 'devis' via la clé étrangère devis_id
    @ManyToOne
    @JoinColumn(name = "devis_id", nullable = false)
    private DevisModel devis;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    // Utilisation de BigDecimal pour correspondre au type DECIMAL(10,2) SQL (idéal pour les montants)
    @Column(name = "montant", nullable = false, precision = 10, scale = 2)
    private BigDecimal montant;

    // Constructeur par défaut obligatoire pour JPA
    public DevisContenuModel() {
    }

    // Getters et Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public DevisModel getDevis() {
        return devis;
    }

    public void setDevis(DevisModel devis) {
        this.devis = devis;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }
}