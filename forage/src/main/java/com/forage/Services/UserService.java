package com.forage.Services;

import com.forage.Models.UserModel;
import com.forage.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) { this.repo = repo; }

    public UserModel authenticate(String username, String password) {
        return repo.findByUsernameAndPassword(username, password);
    }
    
    public List<UserModel> listAll() { return repo.findAll(); }

    public Optional<UserModel> get(Integer id) { return repo.findById(id); }

    public UserModel create(UserModel u) { return repo.save(u); }

    public UserModel update(UserModel u) { return repo.save(u); }

    public void delete(Integer id) { repo.deleteById(id); }
}
