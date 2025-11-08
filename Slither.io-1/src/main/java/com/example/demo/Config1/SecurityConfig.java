package com.example.demo.Config1;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;

import com.example.demo.Service.CustomLogoutSuccessHandler;
import com.example.demo.Service.RoleSuccessHandle;
import jakarta.servlet.FilterChain;
@Configuration
@EnableWebSecurity
public class SecurityConfig {
  private final CustomLogoutSuccessHandler logoutSuccessHandler;
  private final RoleSuccessHandle roleSuccessHandle;
  public SecurityConfig(RoleSuccessHandle roleSuccessHandle,CustomLogoutSuccessHandler logoutSuccessHandler ) {
    this.roleSuccessHandle = roleSuccessHandle;
    this.logoutSuccessHandler=logoutSuccessHandler;
    		
  }

  @Bean
  public PasswordEncoder passwordEncoder(){
    return new BCryptPasswordEncoder();
  }

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http ) throws Exception {
    http
      .csrf(csrf -> csrf.ignoringRequestMatchers("/campaigns/{id}/status","/logout","/viewCampaign","/brand/{id}/status")
    		  
        // nếu không cần JS đọc token, có thể dùng CookieCsrfTokenRepository.withHttpOnlyFalse()
        // nhưng an toàn hơn là để HttpOnly = true (mặc định repo khác hoặc tự tạo)
        .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
      )
      .authorizeHttpRequests(auth -> auth
        .requestMatchers("/login","/register","/Auth/**",
                         "/css/**","/js/**","/images/**","/favicon.ico","/home","/style.css","/job","/detail_job/{id}").permitAll()
        .requestMatchers("/admin/**").hasRole("admin")
        .requestMatchers("/brand/**").hasRole("brand")
        .requestMatchers("/kol/**").hasRole("kol")
        .anyRequest().authenticated()
      )
      .formLogin(f -> f
        .loginPage("/Auth/login")
        .loginProcessingUrl("/login")
        .usernameParameter("email")
        .passwordParameter("password")
        .successHandler(roleSuccessHandle)      // điều hướng theo ROLE
        .failureUrl("/Auth/login?error=true")        // hiển thị thông báo lỗi
        .permitAll()
      )
      .logout(l -> l
        .logoutUrl("/logout")
        .logoutSuccessHandler(logoutSuccessHandler)
        .logoutSuccessUrl("/Auth/login?logout=true")
        .permitAll()
      );

    return http.build();
  }
}
