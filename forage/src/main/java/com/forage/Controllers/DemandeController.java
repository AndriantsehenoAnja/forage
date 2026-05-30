package com.forage.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.forage.Models.DemandeModel;
import com.forage.Models.DemandeStatusModel;
import com.forage.Models.UserModel;
import com.forage.Repository.CommuneRepository;
import com.forage.Repository.DemandeStatusRepository;
import com.forage.Repository.StatusRepository;
import com.forage.Services.ClientService;
import com.forage.Services.DemandeService;
import com.forage.Services.ParametreService;
import jakarta.servlet.http.HttpSession;

@Controller
public class DemandeController {

    private final DemandeService demandeService;
    private final ClientService clientService;
    private final CommuneRepository communeRepository;
    private final DemandeStatusRepository demandeStatusRepository;
    private final StatusRepository statusRepository;
    private final ParametreService parametreService;

    public DemandeController(DemandeService demandeService, ClientService clientService,
            CommuneRepository communeRepository, DemandeStatusRepository demandeStatusRepository,
            StatusRepository statusRepository, ParametreService parametreService) {
        this.demandeService = demandeService;
        this.clientService = clientService;
        this.communeRepository = communeRepository;
        this.demandeStatusRepository = demandeStatusRepository;
        this.statusRepository = statusRepository;
        this.parametreService = parametreService;
    }

    @GetMapping("/demandes/parametres")
    public String parametres(@RequestParam("demandeId") Integer id, Model model) {
        model.addAttribute("parametres", parametreService.getAllAlerteByDemandeId(id));
        return "demande/parametres";
    }
    @GetMapping("/demande/modif/form")
    public String showDemandeStatusForm(Model model) {
        model.addAttribute("statuses", statusRepository.findAll());
        return "devis/modif";
    }
    @GetMapping("/demandes/details")
    public String details(@RequestParam("demandeId") Integer id, Model model) {
        model.addAttribute("demande", demandeStatusRepository.findByDemandeId(id));
        return "demande/detail";
    }

    @GetMapping("/demande/index")
    public String index(Model model) {
        model.addAttribute("demandes", demandeService.getAllDemandes());
        return "demande/index";
    }

    @GetMapping("/demandes/delete")
    public String delete(@RequestParam("demandeId") Integer id, Model model) {
        demandeService.deleteDemande(id);
        model.addAttribute("demandes", demandeService.getAllDemandes());
        return "demande/index";
    }

    @GetMapping("/demandes/form")
    public String showDemandeForm(Model model) {
        model.addAttribute("clients", demandeService.getAllClients());
        model.addAttribute("communes", demandeService.getAllCommunes());
        return "demande/form";
    }

    @PostMapping("/demandes/save")
    @Transactional
    public String saveDemande(@RequestParam Integer clientId, @RequestParam Integer communeId,
            @RequestParam String lieu, @RequestParam String observation, HttpSession session, java.time.LocalDateTime date_action) {
        DemandeModel demande = new DemandeModel();
        demande.setClient(clientService.get(clientId).orElse(null));
        demande.setCommune(communeRepository.findById(communeId).orElse(null));
        demande.setLieu(lieu);

        DemandeStatusModel status = new DemandeStatusModel();
        status.setStatus(statusRepository.findById(1).orElse(null));
        status.setObservations(observation);
        status.setDemande(demande);
        status.setDateAction(date_action);
        status.setUser((UserModel) session.getAttribute("user"));
        try {
            demandeService.saveDemande(demande);
            demandeStatusRepository.save(status);
            return "redirect:/home";
        } catch (IllegalArgumentException e) {
            return "redirect:/demandes/form?error=invalid";
        }
    }
}
