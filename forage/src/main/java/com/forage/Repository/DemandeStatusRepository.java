package com.forage.Repository;

import com.forage.Models.DemandeStatusModel;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DemandeStatusRepository extends JpaRepository<DemandeStatusModel, Integer> {
    void deleteByDemandeId(Integer demandeId);

    DemandeStatusModel findByDemandeId(Integer id);
    List<DemandeStatusModel> findByDemandeIdOrderByDateActionAsc(Integer id);
    DemandeStatusModel findFirstByDemandeIdOrderByDateActionDesc(Integer id);
}
