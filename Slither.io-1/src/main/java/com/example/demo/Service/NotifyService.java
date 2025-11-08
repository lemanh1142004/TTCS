package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Notify;
import com.example.demo.Entity.User;
import com.example.demo.Repository.NotifyRepository;

@Service
public class NotifyService {
	private final NotifyRepository notifyRepository;
	public NotifyService(NotifyRepository notifyRepository) {
		this.notifyRepository = notifyRepository;
	}
	public List<Notify> Thongbao(User recive){
		List<Notify> n = notifyRepository.findAllByReceiverOrderByIdDesc(recive);
		return n;
	}
}
