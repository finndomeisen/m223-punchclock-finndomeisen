package ch.zli.m223.service;

import java.util.HashSet;
import java.util.Objects;

import ch.zli.m223.dto.AuthDto;
import ch.zli.m223.model.ApplicationUser;
import ch.zli.m223.repository.AuthRepository;
import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

// benutzer mit benutzernamen suchen

// passwort vergleichen
// jwt erstellen und signieren

// jwt an controller

@ApplicationScoped
public class AuthService {

    @Inject
    private AuthRepository authRepository;

    public Response login(AuthDto authDto) {
        ApplicationUser user = authRepository.findByBenutzername(authDto.getBenutzername());
        if (user == null || !Objects.equals(authDto.getPasswort(), user.getPasswort())) {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }

        HashSet<String> roles = new HashSet<>();
        if (user.getRoles() != null && !user.getRoles().isBlank()) {
            for (String role : user.getRoles().split(",")) {
                roles.add(role.trim());
            }
        }

        String token = Jwt.upn(user.getBenutzername())
                .issuer("https://example.com/issuer")
                .groups(roles)
                .sign();

        return Response.ok(token).build();
    }
}