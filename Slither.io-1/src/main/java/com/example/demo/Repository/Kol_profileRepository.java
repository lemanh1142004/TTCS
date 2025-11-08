package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.kol_profile;

public interface Kol_profileRepository extends JpaRepository<kol_profile, Long> {
	kol_profile findByUserId(Long id);
	kol_profile findByUser_Id(Long id);
}
