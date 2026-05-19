package com.forage.Services;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.forage.DTO.DevisForm;
import com.forage.Repository.DemandeStatusRepository;
import com.forage.Repository.DevisContenuRepository;
import com.forage.Repository.*;

@Service
public class DevisService {
    private final DemandeStatusRepository demandeStatusRepository;
    private final DevisRepository devisRepository;
    private final DevisContenuRepository devisContenuRepository;
    
    public DevisService(DemandeStatusRepository demandeStatusRepository, DevisRepository devisRepository,
            DevisContenuRepository devisContenuRepository) {
        this.demandeStatusRepository = demandeStatusRepository;
        this.devisRepository = devisRepository;
        this.devisContenuRepository = devisContenuRepository;
    }

    @Transactional
    public void saveDevis(DevisForm devisForm){

    }
}
