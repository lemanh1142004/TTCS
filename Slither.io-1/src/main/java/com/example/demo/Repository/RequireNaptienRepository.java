package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.RequireNapTien;
import com.example.demo.Entity.require_ruttien;

public interface RequireNaptienRepository extends JpaRepository<RequireNapTien, Long> {
    List<RequireNapTien> findAllByUserId(Long brandId);

}
