	package com.example.demo.Service;

import org.springframework.boot.web.servlet.server.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.web.servlet.ServletContextInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import com.example.demo.Repository.UserRepository;

import jakarta.servlet.SessionCookieConfig;

@Configuration
public class SessionCookieConfigCustom {
@Autowired
private UserRepository userRepository;
	   @Bean
	    ApplicationRunner clearJdbcSessions(JdbcTemplate jdbc) {
	        return args -> {
	            jdbc.update("DELETE FROM SPRING_SESSION_ATTRIBUTES");
	            jdbc.update("DELETE FROM SPRING_SESSION");
	            userRepository.suspendAllActive();

	            System.out.println("🧹 Đã xóa toàn bộ session JDBC khi server khởi động lại!");
	        };
	    }
}
