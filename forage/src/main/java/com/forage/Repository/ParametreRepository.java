package com.forage.Repository;

import com.forage.Models.ParametreModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ParametreRepository extends JpaRepository<ParametreModel, Integer> {
    // Permet de retrouver une configuration d'alerte spécifique entre deux transitions de statuts
    List<ParametreModel> findByStatus1IdAndStatus2Id(Integer status1Id, Integer status2Id);
}