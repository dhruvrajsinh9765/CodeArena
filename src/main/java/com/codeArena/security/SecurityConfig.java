package com.codeArena.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource) {

        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

        jdbcUserDetailsManager.setUsersByUsernameQuery(
                "select username, password, active from users where username=?");

        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery(
                "select username, role from users where username=?");

        return jdbcUserDetailsManager;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(configurer ->
                configurer
                        // Participant
                        .requestMatchers(HttpMethod.POST, "/api/participants").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/participants").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/participants/**").hasAnyRole("ADMIN", "PARTICIPANT")
                        .requestMatchers(HttpMethod.PUT, "/api/participants/**").hasAnyRole("ADMIN", "PARTICIPANT")
                        .requestMatchers(HttpMethod.DELETE, "/api/participants/**").hasRole("ADMIN")

                        // ProblemSetter
                        .requestMatchers(HttpMethod.POST, "/api/problemsetters").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/problemsetters").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/problemsetters/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/problemsetters/**").hasAnyRole("ADMIN", "PROBLEM_SETTER")
                        .requestMatchers(HttpMethod.DELETE, "/api/problemsetters/**").hasRole("ADMIN")

                        // Problems
                        .requestMatchers(HttpMethod.GET, "/api/problems").hasAnyRole("ADMIN", "PARTICIPANT", "PROBLEM_SETTER")
                        .requestMatchers(HttpMethod.GET, "/api/problems/**").hasAnyRole("ADMIN", "PARTICIPANT", "PROBLEM_SETTER")
                        .requestMatchers(HttpMethod.POST, "/api/problems").hasAnyRole("ADMIN", "PROBLEM_SETTER")
                        .requestMatchers(HttpMethod.PUT, "/api/problems/**").hasAnyRole("ADMIN", "PROBLEM_SETTER")
                        .requestMatchers(HttpMethod.DELETE, "/api/problems/**").hasRole("ADMIN")

                        // Submissions
                        .requestMatchers(HttpMethod.POST, "/api/submissions").hasAnyRole("ADMIN", "PARTICIPANT")
                        .requestMatchers(HttpMethod.GET, "/api/submissions").hasAnyRole("ADMIN", "PARTICIPANT", "PROBLEM_SETTER")
                        .requestMatchers(HttpMethod.GET, "/api/submissions/**").hasAnyRole("ADMIN", "PARTICIPANT", "PROBLEM_SETTER")

                        .anyRequest().authenticated()
        );

        http.httpBasic(Customizer.withDefaults());
        http.csrf(csrf -> csrf.disable());

        return http.build();
    }
}