package com.example.candidate_service.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true, prePostEnabled = true)
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(new KeycloakRoleConverter());

        http
                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers(HttpMethod.POST, "/api/candidates/user/**").hasAnyRole("hr", "developer")
//                        .requestMatchers(HttpMethod.GET, "/api/candidates", "/api/candidates/**").hasAnyRole("hr", "developer")
//
//                        //for skills
//                        .requestMatchers(HttpMethod.POST, "/api/candidates/**/skills").hasAnyRole("hr")
//                        .requestMatchers(HttpMethod.DELETE, "/api/candidates/**/skills/**").hasAnyRole("hr")
//                        .requestMatchers(HttpMethod.GET, "/api/candidates/**/skills").hasAnyRole("hr",  "developer")
//                        .requestMatchers(HttpMethod.GET, "/api/candidates").hasAnyRole("hr", "developer")
//
//                        .requestMatchers(HttpMethod.POST, "/api/candidates/*").hasAnyRole("hr", "developer",  "candidate")
                        //.hasRole("hr")
                        //.hasAnyRole("hr")

                                // Create candidate by userId
                                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/candidates/user/*").hasAnyRole("hr", "developer")

                                // Candidate profile for current user
                                .requestMatchers(HttpMethod.GET, "/api/candidates/me").hasAnyRole("hr", "developer", "candidate")
                                .requestMatchers(HttpMethod.POST, "/api/candidates/me").hasAnyRole("hr", "developer", "candidate")

                                // All candidates & specific candidate
                                .requestMatchers(HttpMethod.GET, "/api/candidates").hasAnyRole("hr", "developer")
                                .requestMatchers(HttpMethod.GET, "/api/candidates/*").hasAnyRole("hr", "developer")

                                // user details of a candidate
                                .requestMatchers(HttpMethod.GET, "/api/candidates/*/user").hasAnyRole("hr", "developer")

                                // Skills
                                .requestMatchers(HttpMethod.POST, "/api/candidates/*/skills").hasAnyRole("hr", "candidate")
                                .requestMatchers(HttpMethod.GET, "/api/candidates/*/skills").hasAnyRole("hr", "developer")
                                .requestMatchers(HttpMethod.DELETE, "/api/candidates/*/skills/*").hasRole("hr")
                        .anyRequest().authenticated()
                )


                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter))
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                );

        return http.build();
    }
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.addAllowedOrigin("http://localhost:3000"); // for local dev
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}

//.authorizeHttpRequests(auth -> auth
//        .requestMatchers(HttpMethod.GET, "/users/**").hasRole("hr")
//        .requestMatchers(HttpMethod.POST, "/users/**").hasRole("admin")
//        .requestMatchers(HttpMethod.DELETE, "/users/**").hasRole("admin")
//        .anyRequest().authenticated()
//        )


