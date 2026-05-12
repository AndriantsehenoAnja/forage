package com.forage.Services;

import org.springframework.stereotype.Service;
import com.forage.Repository.DemandeRepository;
import com.forage.Models.DemandeModel;
import com.forage.Models.ClientModel;
import com.forage.Models.CommuneModel;
import com.forage.Repository.CommuneRepository;
import java.util.List;
@Service
public class DemandeService {
    private final DemandeRepository demandeRepository;
    private final ClientService clientService;
    private final CommuneRepository communeRepository;

    public DemandeService(DemandeRepository demandeRepository, ClientService clientService, CommuneRepository communeRepository) {
        this.demandeRepository = demandeRepository;
        this.clientService = clientService;
        this.communeRepository = communeRepository;
    }

    public DemandeModel createDemande(DemandeModel demande) {
        return demandeRepository.save(demande);
    }

    public List<DemandeModel> getAllDemandes() {
        return demandeRepository.findAll();
    }

    public List<ClientModel> getAllClients() {
        return clientService.listAll();
    }

    public List<CommuneModel> getAllCommunes() {
        return communeRepository.findAll();
    }

    public DemandeModel saveDemande(DemandeModel demande) {
        return demandeRepository.save(demande);
    }
}
