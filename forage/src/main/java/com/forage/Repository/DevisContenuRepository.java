package com.forage.Repository;

import com.forage.Models.DevisContenuModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DevisContenuRepository extends JpaRepository<DevisContenuModel, Integer> {
    
    // Une méthode personnalisée bien pratique si vous souhaitez récupérer 
    // toutes les lignes d'un devis spécifique plus tard
    List<DevisContenuModel> findByDevisId(Integer devisId);
}