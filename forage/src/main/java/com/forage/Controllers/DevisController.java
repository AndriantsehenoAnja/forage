package com.forage.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;

import com.forage.Services.DemandeService;
import com.forage.Repository.*;
import com.forage.DTO.DevisForm;
import com.forage.DTO.LigneDevisDTO;
import com.forage.Models.*;

@Controller
public class DevisController {
    private final DemandeService demandeService;
    private final TypeDevisRepository typeDevisRepository;

    public DevisController(DemandeService demandeService, TypeDevisRepository typeDevisRepository) {
        this.demandeService = demandeService;
        this.typeDevisRepository = typeDevisRepository;
    }

    @PostMapping("/devis/save")
    public String enregistrerDevis(@ModelAttribute DevisForm devisForm) {
        
        // Exemple de récupération des données principales :
        System.out.println("ID de la Demande : " + devisForm.getDemande());
        System.out.println("Type de Devis sélectionné : " + devisForm.getStatus());
        System.out.println("Date du devis : " + devisForm.getDatetime());
        
        // Parcourir la liste dynamique récupérée du tableau HTML :
        for (LigneDevisDTO ligne : devisForm.getLignes()) {
            System.out.println("--- Nouvelle Ligne ---");
            System.out.println("Nom : " + ligne.getName());
            System.out.println("Quantité : " + ligne.getQuantite());
            System.out.println("Montant : " + ligne.getMontant());
        }
        
        // Ici, vous appliquez votre logique (Sauvegarde en BDD via vos services)
        
        return "redirect:/devis/form"; // Redirection après soumission réussie
    }

    @GetMapping("/api/demandes/{id}")
    @ResponseBody
    public ResponseEntity<DemandeModel> getDemandeById(@PathVariable Integer id) {
        return demandeService.getDemandeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/api/demandes/status/{id}")
    @ResponseBody
    public StatusModel getStatusModel(@PathVariable Integer id) {
        return demandeService.findFirstByDemandeIdOrderByDateActionDesc(id)
                .map(DemandeStatusModel::getStatus)
                .orElse(null);
    }

    @GetMapping("/devis/form")
    public String showDevisForm(Model model) {
        model.addAttribute("typesDevis", typeDevisRepository.findAll());
        return "devis/form";
    }

}
