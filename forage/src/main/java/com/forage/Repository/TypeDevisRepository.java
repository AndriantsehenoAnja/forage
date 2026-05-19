package com.forage.Repository;

import com.forage.Models.TypeDevisModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypeDevisRepository extends JpaRepository<TypeDevisModel, Integer> {
}