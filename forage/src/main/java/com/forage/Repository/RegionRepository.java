package com.forage.Repository;

import com.forage.Models.RegionModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegionRepository extends JpaRepository<RegionModel, Integer> {
}
