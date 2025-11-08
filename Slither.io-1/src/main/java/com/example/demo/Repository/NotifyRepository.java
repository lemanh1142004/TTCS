package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Notify;
import com.example.demo.Entity.User;

public interface NotifyRepository extends JpaRepository<Notify, Long>{
    List<Notify> findAllByReceiverOrderByIdDesc(User receiver);
}
