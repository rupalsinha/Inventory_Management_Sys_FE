package com.sboot.security;

import com.sboot.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    private JWTFilter jwtFilter;


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
        .cors(cors -> cors
                .configurationSource(request -> {
                    var corsConfiguration = new org.springframework.web.cors.CorsConfiguration();
                    corsConfiguration.setAllowedOrigins(java.util.List.of("http://localhost:4200"));
                    corsConfiguration.setAllowedMethods(java.util.List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
                    corsConfiguration.setAllowedHeaders(java.util.List.of("*"));
                    corsConfiguration.setAllowCredentials(true);
                    return corsConfiguration;
                })
            )
        
        
        
        .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/login").permitAll()
                .requestMatchers("/api/users/**").permitAll()
                .requestMatchers("/setup/init").permitAll()
                .requestMatchers("/testmail").permitAll()
                .requestMatchers("/api/users/register").hasRole("ADMIN")
                .requestMatchers("/api/users/reset-password").permitAll()
                .requestMatchers("/api/users/forgot-password").permitAll()
                .requestMatchers("/api/users/unlock-account/**").hasAuthority("ADMIN")
                .requestMatchers("/api/procurement/orders/**").permitAll()
                .requestMatchers("/api/invoices/**").permitAll()
               .requestMatchers("/api/procurement/returns").hasRole("PROCUREMENT_OFFICER")
                .requestMatchers("/api/procurement/orders/internal_order","/api/procurement/orders/purchase_order").permitAll()
                .requestMatchers("/api/production/**").permitAll()
                .requestMatchers("/api/production-tracking/**").hasRole("PRODUCTION_MANAGER")
                .requestMatchers("/api/categories/**").permitAll()
                .requestMatchers("/api/products/**").permitAll()
                .requestMatchers("/api/reports/export/**","/suppliers/**").permitAll()
                .requestMatchers("/api/inventory/dashboard").permitAll()
                .requestMatchers("/api/reports/export/**").permitAll()
                .requestMatchers("/apiproduction/**").permitAll()
                .requestMatchers("/api/low-stock-alerts").permitAll()
                .requestMatchers("/api/track-production").permitAll()

                .requestMatchers("/api/users/reset-password-with-otp",
                        "/api/auth/**",
                        "/api/users/send-otp",
                        "/api/users/verify-otp",
                        "/api/users/roles"
                 
       ).permitAll()
                
                
                .anyRequest().authenticated()
                

            )
            .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        

        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
            throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
       return new BCryptPasswordEncoder();
     }
}
