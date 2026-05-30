package com.forage.Repository;

import com.forage.Models.HeureDeTravailModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HeureDeTravailRepository extends JpaRepository<HeureDeTravailModel, Integer> {
    // Hérite de toutes les méthodes CRUD de base (save, findAll, etc.)
}