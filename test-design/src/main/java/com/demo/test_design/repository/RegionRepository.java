package com.demo.test_design.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.test_design.entity.RegionEntity;

public interface RegionRepository extends JpaRepository<RegionEntity, String> {
    List<RegionEntity> findByUseTypeAndDeleteFlgFalse(String useType);
}
