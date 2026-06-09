package com.example.practicas.security.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * Servicio para la generación y validación de tokens JWT.
 *
 * <p>Gestiona la creación, extracción de datos y validación de tokens JWT
 * utilizando una clave secreta y un tiempo de expiración configurables.</p>
 *
 * @author
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    /**
     * Genera un token JWT para el usuario indicado.
     *
     * @param userDetails datos del usuario autenticado.
     * @return token JWT firmado con la clave secreta.
     */
    String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSigningKey())
                .compact();
    }

    /**
     * Extrae el nombre de usuario del token JWT.
     *
     * @param token token JWT del que extraer el usuario.
     * @return nombre de usuario contenido en el token.
     */
    public String extractUsername(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    /**
     * Valida si el token JWT es válido para el usuario indicado.
     *
     * @param token       token JWT a validar.
     * @param userDetails datos del usuario con el que comparar.
     * @return {@code true} si el token es válido y no ha expirado.
     */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    /**
     * Comprueba si el token JWT ha expirado.
     *
     * @param token token JWT a comprobar.
     * @return {@code true} si el token ha expirado.
     */
    private boolean isTokenExpired(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration()
                .before(new Date());
    }

    /**
     * Genera la clave de firma a partir del secreto configurado en Base64.
     *
     * @return {@link SecretKey} para firmar y verificar tokens JWT.
     */
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
    }
}
