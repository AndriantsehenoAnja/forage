package com.forage.Repository;

import com.forage.Models.DevisModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DevisRepository extends JpaRepository<DevisModel, Integer> {
    DevisModel findFirstByDemandeIdOrderByIdDesc(Integer demandeId);
}