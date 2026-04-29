package team.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Отключаем, чтобы POST работал без токенов
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // Разрешаем всё!
                );
        return http.build();
    }
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf(csrf -> csrf.disable())
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/api/user/user-create").permitAll()
//                        .requestMatchers("/api/user/show-all-users").hasRole("ADMIN")
//                        .anyRequest().authenticated()
//                )
//                .addFilterBefore(new JwtTokenFilter(), UsernamePasswordAuthenticationFilter.class);
//        return http.build();
//    }
}