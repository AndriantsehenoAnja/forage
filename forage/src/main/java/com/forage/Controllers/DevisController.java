package com.forage.Controllers;

import java.io.ObjectInputFilter.Status;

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
import com.forage.Models.DevisContenuModel;
import com.forage.Models.DevisModel;
import com.forage.Repository.DevisRepository;
import com.forage.Repository.DevisContenuRepository;
import com.forage.Repository.DemandeStatusRepository;
import com.forage.DTO.DemadeEndInfo;
import com.forage.Repository.StatusRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class DevisController {
    private final StatusRepository statusRepository;
    private final DemandeStatusRepository demandeStatusRepository;  
    private final DemandeService demandeService;
    private final TypeDevisRepository typeDevisRepository;
    private final DevisService devisService;
    public DevisController(DemandeService demandeService, TypeDevisRepository typeDevisRepository,
        DevisService devisService, DemandeStatusRepository demandeStatusRepository, StatusRepository statusRepository) {
        this.demandeService = demandeService;
        this.typeDevisRepository = typeDevisRepository;
        this.devisService = devisService;
        this.demandeStatusRepository = demandeStatusRepository;
        this.statusRepository = statusRepository;
    }

    @PostMapping("/devis/modif")
    public String modifierDevis(@ModelAttribute DevisForm devisForm,HttpSession session) {
        if(devisForm.getStatus()==2 || devisForm.getStatus()==5){
            devisService.saveDevis(devisForm, session,2);
        }else{
        DemandeStatusModel demandeStatus = new DemandeStatusModel();
        demandeStatus.setDemande(demandeService.getDemandeById(devisForm.getDemande()).orElse(null));
        demandeStatus.setStatus(statusRepository.findById(devisForm.getStatus()).orElse(null));
        demandeStatus.setDateAction(devisForm.getDatetime());
        demandeStatus.setObservations(devisForm.getObservations());
        demandeStatus.setUser((com.forage.Models.UserModel) session.getAttribute("user"));
        demandeStatusRepository.save(demandeStatus);
        }
        return "redirect:/devis/form"; // Redirection après modification réussie
    }
    @GetMapping("/api/demandes/modif/{id}")
    @ResponseBody
    public ResponseEntity<DemadeEndInfo> getDemandeInfoForModification(@PathVariable Integer id) {
        DemadeEndInfo info = new DemadeEndInfo();
        
        // Récupérer la demande
        demandeService.getDemandeById(id).ifPresent(info::setDemandeModel);
        
        // Récupérer le status de la demande
        demandeService.findFirstByDemandeIdOrderByDateActionDesc(id)
                      .ifPresent(info::setDemandeStatusModel);
        
                      
        // Récupérer le devis associé à la demande
        DevisModel devis = devisService.findFirstByDemandeIdOrderByIdDesc(id);
        if (devis != null) {
            info.setDevisModel(devis);
            // Récupérer le contenu du devis
            DevisContenuModel contenu = devisService.getDevisContenuByDevisId(devis.getId());
            info.setDevisContenuModel(contenu);
        }
        
        return ResponseEntity.ok(info);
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
        devisService.saveDevis(devisForm,session,1);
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
