package com.forage.Services;

import com.forage.Models.ClientModel;
import com.forage.Repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    private final ClientRepository repo;

    public ClientService(ClientRepository repo) { this.repo = repo; }

    public List<ClientModel> listAll() { return repo.findAll(); }
    public Optional<ClientModel> get(Integer id) { return repo.findById(id); }
    public ClientModel create(ClientModel c) { return repo.save(c); }
    public ClientModel update(ClientModel c) { return repo.save(c); }
    public void delete(Integer id) { repo.deleteById(id); }
}
