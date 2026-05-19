package com.forage.Services;

import java.util.Optional;
import org.springframework.stereotype.Service;
import com.forage.Repository.DemandeRepository;
import org.springframework.transaction.annotation.Transactional;
import com.forage.Models.DemandeModel;
import com.forage.Models.DemandeStatusModel;
import com.forage.Models.ClientModel;
import com.forage.Models.CommuneModel;
import com.forage.Repository.CommuneRepository;
import com.forage.Repository.DemandeStatusRepository;
import java.util.List;

@Service
public class DemandeService {
    private final DemandeRepository demandeRepository;
    private final ClientService clientService;
    private final CommuneRepository communeRepository;
    private final DemandeStatusRepository demandeStatusRepository;

    public DemandeService(DemandeRepository demandeRepository, ClientService clientService,
            CommuneRepository communeRepository, DemandeStatusRepository demandeStatusRepository) {
        this.demandeRepository = demandeRepository;
        this.clientService = clientService;
        this.communeRepository = communeRepository;
        this.demandeStatusRepository = demandeStatusRepository;
    }

    public Optional<DemandeStatusModel> findFirstByDemandeIdOrderByDateActionDesc(Integer id) {
        return Optional.ofNullable(demandeStatusRepository.findFirstByDemandeIdOrderByDateActionDesc(id));
    }

    public Optional<DemandeModel> getDemandeById(Integer id) {
        return demandeRepository.findById(id);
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

    @Transactional
    public void deleteDemande(Integer id) {
        demandeStatusRepository.deleteByDemandeId(id);
        demandeRepository.deleteById(id);
    }
}
