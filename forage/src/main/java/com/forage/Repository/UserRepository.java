package com.forage.Repository;

import com.forage.Models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserModel, Integer> {
    UserModel findByUsernameAndPassword(String username, String password);
}
