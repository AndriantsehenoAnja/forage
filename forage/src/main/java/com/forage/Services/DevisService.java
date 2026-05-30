package com.forage.Services;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.forage.DTO.DevisForm;
import com.forage.DTO.LigneDevisDTO;
import com.forage.Models.DemandeStatusModel;
import com.forage.Models.DevisContenuModel;
import com.forage.Models.DevisModel;
import com.forage.Models.UserModel;
import com.forage.Repository.DemandeRepository;
import com.forage.Repository.DemandeStatusRepository;
import com.forage.Repository.DevisContenuRepository;
import com.forage.Repository.DevisRepository;
import com.forage.Repository.StatusRepository;
import com.forage.Repository.TypeDevisRepository;

import jakarta.servlet.http.HttpSession;


@Service
public class DevisService {
    private final TypeDevisRepository typeDevisRepository;
    private final DemandeRepository demandeRepository;
    private final DemandeStatusRepository demandeStatusRepository;
    private final DevisRepository devisRepository;
    private final DevisContenuRepository devisContenuRepository;
    private final StatusRepository statusRepository;

    public DevisService(DemandeRepository demandeRepository, DemandeStatusRepository demandeStatusRepository, DevisRepository devisRepository,
            DevisContenuRepository devisContenuRepository, StatusRepository statusRepository, TypeDevisRepository typeDevisRepository) {
        this.demandeRepository = demandeRepository;
        this.demandeStatusRepository = demandeStatusRepository;
        this.devisRepository = devisRepository;
        this.devisContenuRepository = devisContenuRepository;
        this.statusRepository = statusRepository;
        this.typeDevisRepository = typeDevisRepository;
    }


    public DevisModel findFirstByDemandeIdOrderByIdDesc(Integer demandeId) {
        return devisRepository.findFirstByDemandeIdOrderByIdDesc(demandeId);
    }

    public DevisContenuModel getDevisContenuByDevisId(Integer devisId) {
        return devisContenuRepository.findByDevisId(devisId).stream().findFirst().orElse(null);
    }
    @Transactional
    public void saveDevis(DevisForm devisForm,HttpSession session,Integer option){
        DevisModel newdevis = new DevisModel();
        DemandeStatusModel demandeStatus = new DemandeStatusModel();

        try {
            if(devisForm.getStatus()==1){
                demandeStatus.setDemande(demandeRepository.findById(devisForm.getDemande()).orElse(null));
                demandeStatus.setStatus(statusRepository.findById(2).orElse(null));
                demandeStatus.setDateAction(devisForm.getDatetime());
                demandeStatus.setObservations(devisForm.getObservations());
                demandeStatus.setUser((UserModel) session.getAttribute("user"));
                newdevis.setTypeDevis(typeDevisRepository.findById(1).orElse(null));

                demandeStatusRepository.save(demandeStatus);
            } else if(devisForm.getStatus()==5){
                demandeStatus.setDemande(demandeRepository.findById(devisForm.getDemande()).orElse(null));
                demandeStatus.setStatus(statusRepository.findById(5).orElse(null));
                demandeStatus.setDateAction(devisForm.getDatetime());
                demandeStatus.setObservations(devisForm.getObservations());
                demandeStatus.setUser((UserModel) session.getAttribute("user"));
                newdevis.setTypeDevis(typeDevisRepository.findById(2).orElse(null));
                demandeStatusRepository.save(demandeStatus);
            }
             else if(devisForm.getStatus()==2 && option==1){    
                demandeStatus.setDemande(demandeRepository.findById(devisForm.getDemande()).orElse(null));
                demandeStatus.setStatus(statusRepository.findById(5).orElse(null));
                demandeStatus.setDateAction(devisForm.getDatetime());
                demandeStatus.setObservations(devisForm.getObservations());
                demandeStatus.setUser((UserModel) session.getAttribute("user"));
                newdevis.setTypeDevis(typeDevisRepository.findById(2).orElse(null));
                demandeStatusRepository.save(demandeStatus);
            } else if(devisForm.getStatus()==2 && option==2){
                demandeStatus.setDemande(demandeRepository.findById(devisForm.getDemande()).orElse(null));
                demandeStatus.setStatus(statusRepository.findById(2).orElse(null));
                demandeStatus.setDateAction(devisForm.getDatetime());
                demandeStatus.setObservations(devisForm.getObservations());
                demandeStatus.setUser((UserModel) session.getAttribute("user"));
                newdevis.setTypeDevis(typeDevisRepository.findById(1).orElse(null));
                demandeStatusRepository.save(demandeStatus);
            }
            // Enregistrer le devis
            newdevis.setDemande(demandeRepository.findById(devisForm.getDemande()).orElse(null));
            
            DevisModel savedDevis = devisRepository.save(newdevis);

            // Enregistrer les lignes du devis
            for (LigneDevisDTO ligne : devisForm.getLignes()) {
                DevisContenuModel contenu = new DevisContenuModel();
                contenu.setDevis(savedDevis);
                contenu.setName(ligne.getName());
                contenu.setQuantity(ligne.getQuantite());
                contenu.setMontant(ligne.getMontant());
                contenu.setDescription(ligne.getDescription());
                devisContenuRepository.save(contenu);
            }
        } catch (Exception e) {
        }
    }
}
