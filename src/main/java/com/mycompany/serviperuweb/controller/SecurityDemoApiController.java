package com.mycompany.serviperuweb.controller;

import java.util.Map;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo")
public class SecurityDemoApiController {

    @GetMapping("/me")
    public Map<String, Object> identidad(Authentication authentication) {
        return Map.of(
                "usuario", authentication.getName(),
                "autoridades", authentication.getAuthorities().stream()
                        .map(authority -> authority.getAuthority())
                        .toList());
    }

    @GetMapping("/admin")
    public Map<String, String> soloAdministrador() {
        return Map.of("mensaje", "Acceso autorizado para ADMIN.");
    }
}
