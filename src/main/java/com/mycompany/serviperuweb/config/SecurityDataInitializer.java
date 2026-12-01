package com.mycompany.serviperuweb.config;

import com.mycompany.serviperuweb.model.Rol;
import com.mycompany.serviperuweb.model.Usuario;
import com.mycompany.serviperuweb.repository.RolRepository;
import com.mycompany.serviperuweb.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class SecurityDataInitializer implements CommandLineRunner {

    private final RolRepository rolRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final String adminUsername;
    private final String adminPassword;
    private final String clientUsername;
    private final String clientPassword;

    public SecurityDataInitializer(
            RolRepository rolRepository,
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            @Value("${security.admin.username:admin}") String adminUsername,
            @Value("${security.admin.password:Admin123!}") String adminPassword,
            @Value("${security.client.username:cliente}") String clientUsername,
            @Value("${security.client.password:Cliente123!}") String clientPassword) {
        this.rolRepository = rolRepository;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.adminUsername = adminUsername;
        this.adminPassword = adminPassword;
        this.clientUsername = clientUsername;
        this.clientPassword = clientPassword;
    }

    @Override
    @Transactional
    public void run(String... args) {
        Rol adminRole = findOrCreateRole("ADMIN");
        Rol clientRole = findOrCreateRole("CLIENTE");

        if (adminUsername.equalsIgnoreCase(clientUsername)) {
            throw new IllegalStateException("Las cuentas ADMIN y CLIENTE deben tener usuarios distintos.");
        }

        createUserIfMissing(adminUsername, adminPassword, adminRole);
        createUserIfMissing(clientUsername, clientPassword, clientRole);
    }

    private Rol findOrCreateRole(String name) {
        return rolRepository.findByNombre(name)
                .orElseGet(() -> rolRepository.save(new Rol(name)));
    }

    private void createUserIfMissing(String username, String rawPassword, Rol role) {
        if (usuarioRepository.findByUsername(username).isPresent()) {
            return;
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(username.trim());
        usuario.setPassword(passwordEncoder.encode(rawPassword));
        usuario.setEnabled(true);
        usuario.addRole(role);
        usuarioRepository.save(usuario);
    }
}
