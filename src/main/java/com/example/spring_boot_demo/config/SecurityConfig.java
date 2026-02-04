package com.example.spring_boot_demo.config;

import com.example.spring_boot_demo.services.CustomUserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http.authorizeHttpRequests(authz ->
                authz.requestMatchers(HttpMethod.POST,"/api/users/new").permitAll()
                        .requestMatchers("/api/users/**").authenticated()
                        .anyRequest().permitAll()

                )
                //.formLogin(form -> form.permitAll().defaultSuccessUrl("/dashboard"))
                .csrf(csrf->csrf.disable())
                .sessionManagement(sess->sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        ;
        return http.build();
    }
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder){
//        UserDetails user= User.withUsername("Alice").password(passwordEncoder.encode("alice123")).roles("USER").build();
//        UserDetails admin=User.withUsername("Bob").password(passwordEncoder.encode("admin123")).roles("ADMIN").build();
//        return new InMemoryUserDetailsManager(user,admin);
        return new CustomUserService();
    }
    @Bean
    public DaoAuthenticationProvider authenticationProvider(UserDetailsService userDetailsService,PasswordEncoder passwordEncoder){
    DaoAuthenticationProvider authProvider= new DaoAuthenticationProvider(userDetailsService);
    authProvider.setPasswordEncoder(passwordEncoder);
    return authProvider;
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder){
    return new ProviderManager(List.of(authenticationProvider(userDetailsService, passwordEncoder)));
    }
}
