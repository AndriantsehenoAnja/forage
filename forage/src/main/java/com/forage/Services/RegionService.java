package com.forage.Services;

import com.forage.Models.RegionModel;
import com.forage.Repository.RegionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegionService {

    private final RegionRepository repo;

    public RegionService(RegionRepository repo) { this.repo = repo; }

    public List<RegionModel> listAll() { return repo.findAll(); }
    public Optional<RegionModel> get(Integer id) { return repo.findById(id); }
    public RegionModel create(RegionModel r) { return repo.save(r); }
    public RegionModel update(RegionModel r) { return repo.save(r); }
    public void delete(Integer id) { repo.deleteById(id); }
}
