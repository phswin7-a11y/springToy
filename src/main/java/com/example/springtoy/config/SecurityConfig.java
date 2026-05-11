package com.example.springtoy.config;

import com.example.springtoy.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * 스프링 시큐리티 설정을 담당하는 클래스입니다.
 * 인증(로그인)과 인가(권한 제어)에 관한 규칙을 정의합니다.
 */
@Configuration
@EnableWebSecurity // 스프링 시큐리티를 활성화합니다.
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    /**
     * 비밀번호 암호화를 위한 Bean입니다.
     * BCrypt 해시 함수를 사용하여 비밀번호를 안전하게 저장합니다.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 인증을 관리하는 AuthenticationManager를 Bean으로 등록합니다.
     * 로그인 시 사용자 정보와 비밀번호를 확인할 때 사용됩니다.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    /**
     * HTTP 보안 관련 설정을 정의하는 핵심 메서드입니다.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // REST API이므로 CSRF 보안 기능을 끕니다.
                .csrf(AbstractHttpConfigurer::disable)
                // 세션을 사용하지 않고 Stateless(JWT) 방식으로 운영합니다.
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // URL별 접근 권한을 설정합니다.
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll() // 로그인, 회원가입은 누구나 허용
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll() // 스웨거 문서는 누구나 허용
                        .anyRequest().authenticated() // 그 외 모든 요청은 로그인이 필요함
                )
                // JWT 필터를 시큐리티 필터 체인 앞단에 배치합니다. (사용자 이름/비밀번호 확인 전에 토큰부터 확인)
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
