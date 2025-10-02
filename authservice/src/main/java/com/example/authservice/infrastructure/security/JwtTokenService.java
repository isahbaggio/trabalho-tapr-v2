package com.example.authservice.infrastructure.security;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.example.authservice.application.ports.TokenService;
import com.example.authservice.domain.refresh.RefreshToken;
import com.example.authservice.domain.refresh.RefreshTokenRepository;
import com.example.authservice.domain.user.User;
import com.example.authservice.infrastructure.config.JwtProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import java.util.UUID;
@Component
@RequiredArgsConstructor
public class JwtTokenService implements TokenService {
    private final JwtProperties props;
    private final RefreshTokenRepository refreshRepo;
    private Algorithm algorithm() {
        return Algorithm.HMAC256(props.getSecret().getBytes(StandardCharsets.UTF_8));
    }
    @Override
    public TokenPair issue(User user) {
        Instant now = Instant.now();
        Algorithm algorithm = algorithm();
        Instant accessExpires = now.plusSeconds(props.getAccessTtlSeconds());
        String accessToken = JWT.create()
                .withIssuer(props.getIssuer())
                .withAudience(props.getAudience())
                .withSubject(user.getId().toString())
                .withIssuedAt(Date.from(now))
                .withExpiresAt(Date.from(accessExpires))
                .withClaim("type", "access")
                .withClaim("email", user.getEmail().getValue())
                .withClaim("role", user.getRole().getValue().name())
                .withClaim("level", user.getRole().getValue().getLevel())
                .sign(algorithm);
        String refreshPlain = UUID.randomUUID().toString() + "." + UUID.randomUUID();
        String refreshHash = sha256(refreshPlain);
        Instant refreshExpires = now.plusSeconds(props.getRefreshTtlSeconds());
        RefreshToken toSave = RefreshToken.builder()
                .userId(user.getId())
                .tokenHash(refreshHash)
                .expiresAt(refreshExpires)
                .revoked(false)
                .build();
        refreshRepo.save(toSave);
        return new TokenPair(accessToken, refreshPlain, props.getAccessTtlSeconds());
    }
    private String sha256(String s) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return Base64.getEncoder().encodeToString(md.digest(s.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new IllegalStateException("Unable to hash refresh token", e);
        }
    }
}