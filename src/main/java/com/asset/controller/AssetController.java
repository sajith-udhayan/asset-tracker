package com.asset.controller;

import com.asset.model.Asset;
import com.asset.service.AssetService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assets")
public class AssetController {

    private final AssetService s;

    public AssetController(AssetService s) {
        this.s = s;
    }

    // ✅ Create Asset
    @PostMapping
    public Asset create(@RequestBody Asset a) {
        return s.create(a);
    }

    // ✅ Get All (only non-deleted)
    @GetMapping
    public List<Asset> getAll() {
        return s.getAll();
    }

    // ✅ Get By ID (only if not deleted)
    @GetMapping("/{id}")
    public Asset get(@PathVariable Long id) {
        return s.getById(id);
    }

    // ✅ Update Asset
    @PatchMapping("/{id}")
    public Asset update(@PathVariable Long id, @RequestBody Asset a) {
        return s.update(id, a);
    }

    // ✅ SOFT DELETE (important change)
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        s.softDelete(id); // 🔥 changed here
        return "Asset soft deleted successfully";
    }

    // ✅ SEARCH API (NEW)
    @GetMapping("/search")
    public List<Asset> search(@RequestParam String name) {
        return s.search(name);
    }
}