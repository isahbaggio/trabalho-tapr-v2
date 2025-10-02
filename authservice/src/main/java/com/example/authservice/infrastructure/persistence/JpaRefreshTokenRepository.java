package com.example.authservice.infrastructure.persistence;
import com.example.authservice.domain.refresh.RefreshToken;
import com.example.authservice.domain.refresh.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
@Repository
@RequiredArgsConstructor
public class JpaRefreshTokenRepository implements RefreshTokenRepository {
    private final SpringDataRefreshJpa jpa;
    @Override
    public RefreshToken save(RefreshToken token) {
        return jpa.save(token);
    }
    @Override
    public Optional<RefreshToken> findActiveByHash(String tokenHash) {
        return jpa.findByTokenHashAndRevokedFalseAndExpiresAtAfter(tokenHash, Instant.now());
    }
    @Override
    @Transactional
    public void revoke(UUID id) {
        jpa.findById(id).ifPresent(rt -> {
            rt.setRevoked(true);
            jpa.save(rt);
        });
    }
    @Override
    public void deleteById(UUID id) {
        jpa.deleteById(id);
    }
}