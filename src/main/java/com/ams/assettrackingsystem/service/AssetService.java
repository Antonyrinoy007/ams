package com.ams.assettrackingsystem.service;

import com.ams.assettrackingsystem.model.Asset;
import com.ams.assettrackingsystem.repository.AssetRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AssetService {

    private final AssetRepository assetRepository;

    public AssetService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public Asset createAsset(Asset asset) {
        return assetRepository.save(asset);
    }

    public List<Asset> getAllAssets() {
        return assetRepository.findByDeletedFalse();
    }

    public Optional<Asset> getAssetById(Long id) {
        return assetRepository.findByIdAndDeletedFalse(id);
    }

    public Asset updateAsset(Long id, Asset updatedAsset) {
        return assetRepository.findByIdAndDeletedFalse(id).map(asset -> {
            asset.setName(updatedAsset.getName());
            asset.setDescription(updatedAsset.getDescription());
            return assetRepository.save(asset);
        }).orElseThrow(() -> new RuntimeException("Asset not found or already deleted with id: " + id));
    }

    public void softDeleteAsset(Long id) {
        assetRepository.findById(id).ifPresent(asset -> {
            asset.setDeleted(true);
            assetRepository.save(asset);
        });
    }
}
