package ch.zli.m223.controller;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import ch.zli.m223.dto.AuthDto;
import ch.zli.m223.service.AuthService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

// anmeldung prüfen

// 200 ok + jwt an browser

@Path("/auth")
@Tag(name = "Authentication", description = "Authentication")
public class AuthController {

    @Inject
    AuthService authService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Logs in and returns a JWT.")
    public Response login(@Valid AuthDto authDto) {
        return authService.login(authDto);
    }

}
