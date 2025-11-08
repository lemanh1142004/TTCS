package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.require_ruttien;

public interface Require_ruttienRepository extends JpaRepository<require_ruttien, Long>{
    List<require_ruttien> findAllByUserId(Long brandId);
}
