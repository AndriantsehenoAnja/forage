package com.forage.Repository;

import com.forage.Models.ContenuDevisModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContenuDevisRepository extends JpaRepository<ContenuDevisModel, Integer> {
}