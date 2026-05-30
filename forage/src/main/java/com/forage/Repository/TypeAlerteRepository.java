package com.forage.Repository;

import com.forage.Models.TypeAlerteModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TypeAlerteRepository extends JpaRepository<TypeAlerteModel, Integer> {
    // Pratique pour chercher une alerte par son nom unique
    Optional<TypeAlerteModel> findByName(String name);
}