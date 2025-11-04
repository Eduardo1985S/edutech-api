package com.escola.controller;

import com.escola.security.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticação", description = "Endpoints de autenticação")
public class AuthController {
    
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    @Operation(summary = "Realizar login e obter token JWT")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest request) {
        // Simplificado: em produção, validar usuário/senha no banco
        if ("admin".equals(request.username()) && "admin123".equals(request.password())) {
            String token = jwtUtil.generateToken(request.username());
            return ResponseEntity.ok(new TokenResponse(token, "Bearer"));
        }
        return ResponseEntity.status(401).body(null);
    }

    public record LoginRequest(String username, String password) {}
    public record TokenResponse(String token, String type) {}
}
