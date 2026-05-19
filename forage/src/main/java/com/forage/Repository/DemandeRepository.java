package com.forage.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.forage.Models.DemandeModel;
public interface DemandeRepository extends JpaRepository<DemandeModel, Integer> {
    void deleteById(Integer id);
}
