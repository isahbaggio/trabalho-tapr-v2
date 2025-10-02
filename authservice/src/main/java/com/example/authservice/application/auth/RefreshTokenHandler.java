package com.example.authservice.application.auth;
import com.example.authservice.application.ports.TokenService;
import com.example.authservice.domain.refresh.RefreshToken;
import com.example.authservice.domain.refresh.RefreshTokenRepository;
import com.example.authservice.domain.user.User;
import com.example.authservice.domain.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.Base64;
import java.util.UUID;
@Service
@RequiredArgsConstructor
public class RefreshTokenHandler {
    private final RefreshTokenRepository refreshRepo;
    private final UserRepository userRepo;
    private final TokenService tokenService;
    public TokenService.TokenPair refresh(String refreshPlain) {
        String hash = sha256(refreshPlain);
        RefreshToken rt = refreshRepo.findActiveByHash(hash)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh token inválido/expirado"));
        User user = userRepo.findById(rt.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuário não encontrado"));
        refreshRepo.revoke(rt.getId());
        return tokenService.issue(user);
    }
    public void logout(String refreshPlain) {
        String hash = sha256(refreshPlain);
        RefreshToken rt = refreshRepo.findActiveByHash(hash)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh token inválido/expirado"));
        refreshRepo.revoke(rt.getId());
    }
    private String sha256(String s) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return Base64.getEncoder().encodeToString(md.digest(s.getBytes()));
        } catch (Exception e) {
            throw new IllegalStateException("hash error", e);
        }
    }
}