package com.forage.Repository;

import com.forage.Models.StatusModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusRepository extends JpaRepository<StatusModel, Integer> {
}
