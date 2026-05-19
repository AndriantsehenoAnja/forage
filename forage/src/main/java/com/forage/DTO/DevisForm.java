package com.forage.DTO;

import java.util.ArrayList;
import java.util.List;

public class DevisForm {
    private Integer demande;       // Correspond à name="demande"
    private Integer status;        // Correspond à name="status"
    private String datetime;       // Correspond à name="datetime"
    
    // Initialiser la liste évite les NullPointerException lors de la liaison
    private List<LigneDevisDTO> lignes = new ArrayList<>();

    public DevisForm() {}

    // Getters et Setters
    public Integer getDemande() { return demande; }
    public void setDemande(Integer demande) { this.demande = demande; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public String getDatetime() { return datetime; }
    public void setDatetime(String datetime) { this.datetime = datetime; }

    public List<LigneDevisDTO> getLignes() { return lignes; }
    public void setLignes(List<LigneDevisDTO> lignes) { this.lignes = lignes; }
}