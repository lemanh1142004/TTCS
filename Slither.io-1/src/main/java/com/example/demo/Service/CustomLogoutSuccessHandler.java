package com.example.demo.Service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.stereotype.Component;

import com.example.demo.Enum.Status;
import com.example.demo.Repository.UserRepository;
import java.io.IOException;

@Component
public class CustomLogoutSuccessHandler implements LogoutSuccessHandler {

    @Autowired
    private UserRepository repository;

    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response,
                                Authentication authentication) throws IOException {
        if (authentication != null) {
            User springUser = (User) authentication.getPrincipal();
            String email = springUser.getUsername(); // hoặc username tuỳ hệ thống bạn

            // Tìm user trong DB
            com.example.demo.Entity.User user = repository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy user: " + email));

            // Cập nhật status = LOGOUT
            user.setStatus(Status.suspended);
            repository.save(user);

            System.out.println("🚪 " + email + " đã đăng xuất - status = LOGOUT");
        }

        // Chuyển hướng về trang login
        response.sendRedirect("/login?logout=true");
    }
}
