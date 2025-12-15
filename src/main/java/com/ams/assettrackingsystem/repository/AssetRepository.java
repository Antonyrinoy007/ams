package com.ams.assettrackingsystem.repository;

import com.ams.assettrackingsystem.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    List<Asset> findByDeletedFalse();
    Optional<Asset> findByIdAndDeletedFalse(Long id);
}
