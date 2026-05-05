package com.forage.Services;

import com.forage.Models.DistrictModel;
import com.forage.Repository.DistrictRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DistrictService {

    private final DistrictRepository repo;

    public DistrictService(DistrictRepository repo) { this.repo = repo; }

    public List<DistrictModel> listAll() { return repo.findAll(); }
    public Optional<DistrictModel> get(Integer id) { return repo.findById(id); }
    public DistrictModel create(DistrictModel d) { return repo.save(d); }
    public DistrictModel update(DistrictModel d) { return repo.save(d); }
    public void delete(Integer id) { repo.deleteById(id); }
}
