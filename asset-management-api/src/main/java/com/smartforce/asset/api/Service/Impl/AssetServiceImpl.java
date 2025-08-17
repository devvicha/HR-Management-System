package com.smartforce.asset.api.Service.Impl;

import com.smartforce.asset.api.Model.Asset;
import com.smartforce.asset.api.Repository.AssetRepository;
import com.smartforce.asset.api.Service.AssetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AssetServiceImpl implements AssetService {

    @Autowired
    private AssetRepository assetRepository;

    @Override
    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    @Override
    public Asset saveAsset(Asset asset) {
        return assetRepository.save(asset);
    }

    @Override
    public Asset updateAsset(String id, Asset asset) {
        Optional<Asset> existingAsset = assetRepository.findById(id);
        if (existingAsset.isPresent()) {
            Asset updatedAsset = existingAsset.get();
            updatedAsset.setAssetName(asset.getAssetName());
            updatedAsset.setQuantity(asset.getQuantity());
            updatedAsset.setType(asset.getType());
            updatedAsset.setDepartmentName(asset.getDepartmentName());
            updatedAsset.setCategoryName(asset.getCategoryName());
            return assetRepository.save(updatedAsset);
        }
        return null;
    }

    @Override
    public void deleteAsset(String id) {
        assetRepository.deleteById(id);
    }
}
