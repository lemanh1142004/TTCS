package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.session.SessionDestroyedEvent;
import org.springframework.stereotype.Component;

import com.example.demo.Enum.*;
import com.example.demo.Repository.UserRepository;

@Component //đưa vào trong context của spring boot và được spring boot quản lý
public class SessionEventListener implements ApplicationListener<SessionDestroyedEvent> {
//ApplicationListener : lắng nghe sự kiện , SessionDestroydEvent : sự kiện hủy Session
    @Autowired
    private UserRepository userRepository;

    @Override
    public void onApplicationEvent(SessionDestroyedEvent event) {
        event.getSecurityContexts().forEach(ctx -> {
            Authentication auth = ctx.getAuthentication();
            if (auth != null && auth.getPrincipal() instanceof User springUser) {
                String email = springUser.getUsername();

                com.example.demo.Entity.User user =
                        userRepository.findByEmail(email).orElse(null);
                if (user != null && user.getStatus() == Status.active) {
                    user.setStatus(Status.suspended);
                    userRepository.save(user);
                    System.out.println("🕓 Phiên của user " + email + " hết hạn → status=LOGOUT");
                }
            }
        });
    }
}
