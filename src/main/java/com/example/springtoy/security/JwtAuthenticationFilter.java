package com.example.springtoy.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * 모든 HTTP 요청마다 한 번씩 실행되어 JWT 토큰의 유무를 검사하는 필터입니다.
 * 유효한 토큰이 있다면 해당 사용자를 인증된 유저로 시큐리티 컨텍스트에 등록합니다.
 */
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider tokenProvider;
    private final CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        // 1. 요청 헤더에서 토큰을 추출합니다.
        String token = getJwtFromRequest(request);

        // 2. 토큰이 존재하고 형식이 맞다면 검증을 시작합니다.
        if (StringUtils.hasText(token)) {
            // 토큰에서 사용자 아이디를 꺼냅니다.
            String username = tokenProvider.extractUsername(token);
            
            // 아이디가 있고, 아직 현재 요청에 대해 인증 처리가 되지 않았다면
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // DB에서 사용자 상세 정보를 조회합니다.
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                
                // 토큰이 기술적으로 유효하다면 (서명 일치, 시간 미만료 등)
                if (tokenProvider.validateToken(token, userDetails)) {
                    // 시큐리티 인증 객체를 생성합니다.
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities());
                    
                    // 요청에 대한 상세 정보(IP 등)를 추가합니다.
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    
                    // 핵심: 시큐리티 시스템에 "이 유저는 인증됨"이라고 명패를 달아줍니다.
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        }

        // 다음 필터로 요청을 넘깁니다. (로그인이 필요 없는 URL은 그냥 통과하게 됨)
        filterChain.doFilter(request, response);
    }

    /**
     * HTTP 요청 헤더의 'Authorization' 항목에서 실제 토큰값만 추출합니다.
     * 형식: "Bearer [TokenValue]"
     */
    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}
