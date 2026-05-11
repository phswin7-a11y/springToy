package com.example.springtoy.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * JWT 토큰의 생성, 파싱, 검증을 담당하는 클래스입니다.
 */
@Component
public class JwtTokenProvider {

    // application.yml에 정의된 비밀키입니다.
    @Value("${jwt.secret:vmfhaltjskstskytstktjvjsdjkvjdsksdfjksdfjksdfjksdfjksdfj}")
    private String secretKey;

    // 토큰 유효 시간 (기본 24시간)입니다.
    @Value("${jwt.expiration:86400000}")
    private long validityInMilliseconds;

    private SecretKey key;

    /**
     * 클래스 생성 후 비밀키 문자열을 SecretKey 객체로 변환합니다.
     */
    @PostConstruct
    protected void init() {
        key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 사용자 정보를 바탕으로 JWT 토큰을 생성합니다.
     */
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, userDetails.getUsername());
    }

    /**
     * 실제로 JWT를 빌드하는 내부 메서드입니다.
     */
    private String createToken(Map<String, Object> claims, String subject) {
        Date now = new Date();
        Date validity = new Date(now.getTime() + validityInMilliseconds);

        return Jwts.builder()
                .claims(claims)      // 추가 정보 (현재는 비어있음)
                .subject(subject)    // 토큰 주인 (username)
                .issuedAt(now)       // 발행 시간
                .expiration(validity) // 만료 시간
                .signWith(key)       // 서명 (비밀키로 암호화)
                .compact();
    }

    /**
     * 토큰이 유효한지 확인합니다. (사용자 일치 여부 및 만료 체크)
     */
    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    /**
     * 토큰에서 사용자 아이디(Subject)를 추출합니다.
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * 토큰에서 특정 정보(Claim)를 추출하는 범용 메서드입니다.
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * 토큰을 복호화하여 내부의 모든 정보를 가져옵니다.
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * 토큰이 만료되었는지 확인합니다.
     */
    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * 토큰의 만료 날짜를 추출합니다.
     */
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }
}
