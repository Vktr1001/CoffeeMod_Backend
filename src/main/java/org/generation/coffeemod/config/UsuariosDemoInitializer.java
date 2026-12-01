package org.generation.coffeemod.config;

import org.generation.coffeemod.models.Usuario;
import org.generation.coffeemod.repositories.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// Al arrancar, cambia las contraseñas de ejemplo del script de inserts ("hash_prueba_XX")
// por contraseñas de demo cifradas con BCrypt:
//   administradores -> Admin123
//   compradores     -> Prueba123
// Solo toca usuarios que siguen con la contraseña de ejemplo; los demás no se modifican.
@Component
public class UsuariosDemoInitializer implements CommandLineRunner {

    private static final String PREFIJO_EJEMPLO = "hash_prueba_";

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuariosDemoInitializer(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        int actualizados = 0;
        for (Usuario usuario : usuarioRepository.findAll()) {
            String actual = usuario.getContrasena();
            if (actual != null && actual.startsWith(PREFIJO_EJEMPLO)) {
                boolean esAdmin = usuario.getRol() != null
                        && "administrador".equalsIgnoreCase(usuario.getRol().getNombre());
                usuario.setContrasena(passwordEncoder.encode(esAdmin ? "Admin123" : "Prueba123"));
                usuarioRepository.save(usuario);
                actualizados++;
            }
        }
        if (actualizados > 0) {
            System.out.println("[CoffeeMod] Contraseñas de demo listas para " + actualizados + " usuarios de prueba.");
        }
    }
}
