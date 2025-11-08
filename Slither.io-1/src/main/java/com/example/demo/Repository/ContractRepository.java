package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.Entity.Contract;

public interface ContractRepository extends JpaRepository<Contract,Long> {
	List<Contract> findByKolUserId(Long id);
	
}
