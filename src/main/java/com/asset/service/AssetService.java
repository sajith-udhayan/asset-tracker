package com.asset.service;

import com.asset.model.Asset;
import com.asset.repository.AssetRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AssetService {
    private final AssetRepository repo;

    public AssetService(AssetRepository repo) {
        this.repo = repo;
    }

    public Asset create(Asset a) {
        return repo.save(a);
    }

    public List<Asset> getAll() {
        return repo.findByIsDeletedFalse();
    }

    public Asset get(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Asset update(Long id, Asset u) {
        Asset a = repo.findById(id).orElseThrow();
        if (u.getName() != null)
            a.setName(u.getName());
        if (u.getType() != null)
            a.setType(u.getType());
        return repo.save(a);
    }

    public void delete(Long id) {
        Asset a = repo.findById(id).orElseThrow();
        a.setDeleted(true);
        repo.save(a);
    }

    public List<Asset> search(String name) {
        return repo.findByNameContainingAndIsDeletedFalse(name);
    }
}
