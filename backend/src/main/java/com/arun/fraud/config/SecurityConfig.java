package com.arun.fraud.config;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import java.util.List;
/**
 * Stateless security: no server session, every request carries its JWT.
 * Auth and health are open; alerts are ADMIN only, because only an
 * admin should approve or block a risky payment. Everything else
 * needs a logged-in user.
 * JwtAuthenticationFilter reads the Bearer token and fills the
 * security context (with ROLE_USER or ROLE_ADMIN) before Spring
 * checks the rules below. hasRole("ADMIN") looks for ROLE_ADMIN.
 */
@Configuration
public class SecurityConfig {
  private final JwtAuthenticationFilter jwtFilter;
  public SecurityConfig(JwtAuthenticationFilter jwtFilter){ this.jwtFilter = jwtFilter; }

  @Bean PasswordEncoder passwordEncoder(){ return new BCryptPasswordEncoder(); }

  @Bean SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.csrf(csrf->csrf.disable())
      .cors(cors->cors.configurationSource(corsConfigurationSource()))
      .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
      .authorizeHttpRequests(a->a
        .requestMatchers(HttpMethod.OPTIONS,"/**").permitAll()
        .requestMatchers("/api/auth/**","/api/transactions/health","/health").permitAll()
        // Order matters: this rule must come before anyRequest().
        // A normal USER can make payments, but cannot see or review alerts.
        .requestMatchers("/api/alerts/**").hasRole("ADMIN")
        .anyRequest().authenticated())
      .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    return http.build();
  }

  // Angular runs on localhost:4200 in dev, so the browser needs this
  // permission before it will call the backend on localhost:8080.
  @Bean CorsConfigurationSource corsConfigurationSource(){
    CorsConfiguration config = new CorsConfiguration();
    config.setAllowedOrigins(List.of("http://localhost:4200"));
    config.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));
    config.setAllowedHeaders(List.of("*"));
    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", config);
    return source;
  }
}
