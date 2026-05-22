package com.forage.DTO;

import java.math.BigDecimal;

public class LigneDevisDTO {
    private String name;
    private Integer quantite;
    private String description;
    private BigDecimal montant;

    // Constructeur vide obligatoire pour Spring
    public LigneDevisDTO() {}

    // Getters et Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getQuantite() { return quantite; }
    public void setQuantite(Integer quantite) { this.quantite = quantite; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getMontant() { return montant; }
    public void setMontant(BigDecimal montant) { this.montant = montant; }
}