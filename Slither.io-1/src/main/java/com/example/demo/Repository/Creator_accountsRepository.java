package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.CreatorAccount;
import com.example.demo.Entity.User;

public interface Creator_accountsRepository extends JpaRepository<CreatorAccount, Long> {
	List<CreatorAccount> findByCreatorUser(User creatorUser);
	
}
