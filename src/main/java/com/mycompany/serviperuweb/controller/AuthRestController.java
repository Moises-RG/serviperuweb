package com.mycompany.serviperuweb.controller;

import com.mycompany.serviperuweb.model.SolicitudForm;
import com.mycompany.serviperuweb.security.JwtService;
import com.mycompany.serviperuweb.service.SolicitudService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api")
public class AuthRestController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final SolicitudService solicitudService;

    public AuthRestController(AuthenticationManager authenticationManager,
                              JwtService jwtService,
                              SolicitudService solicitudService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.solicitudService = solicitudService;
    }

    @PostMapping("/auth/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.username(), request.password()));
            String token = jwtService.generateToken((UserDetails) authentication.getPrincipal());
            return new AuthResponse("Bearer", token, jwtService.getExpirationMs());
        } catch (AuthenticationException ex) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario o contraseña incorrectos.");
        }
    }

    @GetMapping("/solicitudes")
    public List<SolicitudResponse> listarSolicitudes() {
        return solicitudService.listarTodas().stream()
                .map(this::toResponse)
                .toList();
    }

    private SolicitudResponse toResponse(SolicitudForm solicitud) {
        return new SolicitudResponse(solicitud.getId(), solicitud.getFecha(), solicitud.getRemitente(),
                solicitud.getDistrito(), solicitud.getTipoServicio(), solicitud.getAsunto(), solicitud.getEstado());
    }

    public record LoginRequest(@NotBlank String username, @NotBlank String password) { }
    public record AuthResponse(String tokenType, String accessToken, long expiresInMs) { }
    public record SolicitudResponse(Long id, LocalDate fecha, String remitente, String distrito,
                                    String tipoServicio, String asunto, String estado) { }
}
