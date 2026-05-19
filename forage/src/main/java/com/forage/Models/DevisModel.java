package com.forage.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "devis")
public class DevisModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Supposant que vous avez déjà un modèle DemandeModel
    @ManyToOne
    @JoinColumn(name = "demande_id", nullable = false)
    private DemandeModel demande;

    @ManyToOne
    @JoinColumn(name = "type_devis_id", nullable = false)
    private TypeDevisModel typeDevis;

    public DevisModel() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public DemandeModel getDemande() {
        return demande;
    }

    public void setDemande(DemandeModel demande) {
        this.demande = demande;
    }

    public TypeDevisModel getTypeDevis() {
        return typeDevis;
    }

    public void setTypeDevis(TypeDevisModel typeDevis) {
        this.typeDevis = typeDevis;
    }
}