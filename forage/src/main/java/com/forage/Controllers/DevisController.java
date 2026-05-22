package com.forage.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.forage.DTO.DevisForm;
import com.forage.DTO.LigneDevisDTO;
import com.forage.Models.DemandeModel;
import com.forage.Models.DemandeStatusModel;
import com.forage.Models.StatusModel;
import com.forage.Repository.TypeDevisRepository;
import com.forage.Services.DemandeService;
import com.forage.Services.DevisService;

import jakarta.servlet.http.HttpSession;

@Controller
public class DevisController {
    private final DemandeService demandeService;
    private final TypeDevisRepository typeDevisRepository;
    private final DevisService devisService;
    public DevisController(DemandeService demandeService, TypeDevisRepository typeDevisRepository,DevisService devisService) {
        this.demandeService = demandeService;
        this.typeDevisRepository = typeDevisRepository;
        this.devisService = devisService;
    }

    @PostMapping("/devis/save")
    public String enregistrerDevis(@ModelAttribute DevisForm devisForm,HttpSession session) {
        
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
        devisService.saveDevis(devisForm,session);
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
