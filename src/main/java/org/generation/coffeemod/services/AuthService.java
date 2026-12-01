package org.generation.coffeemod.services;

import org.generation.coffeemod.dto.LoginRequest;
import org.generation.coffeemod.dto.RegistroRequest;
import org.generation.coffeemod.dto.SesionResponse;
import org.generation.coffeemod.exceptions.CredencialesInvalidasException;
import org.generation.coffeemod.models.Rol;
import org.generation.coffeemod.models.Usuario;
import org.generation.coffeemod.repositories.RolRepository;
import org.generation.coffeemod.repositories.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    private static final String ROL_POR_DEFECTO = "comprador";

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository, RolRepository rolRepository,
                       PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Revisa correo y contraseña; si coinciden regresa los datos de la sesión
    public SesionResponse login(LoginRequest datos) {
        if (datos == null || estaVacio(datos.correo()) || estaVacio(datos.contrasena())) {
            throw new IllegalArgumentException("Correo y contraseña son obligatorios");
        }

        Usuario usuario = usuarioRepository.findByCorreo(datos.correo().trim().toLowerCase())
                .orElseThrow(() -> new CredencialesInvalidasException("Correo o contraseña incorrectos"));

        if (!passwordEncoder.matches(datos.contrasena(), usuario.getContrasena())) {
            throw new CredencialesInvalidasException("Correo o contraseña incorrectos");
        }

        if (Boolean.FALSE.equals(usuario.getActivo())) {
            throw new CredencialesInvalidasException("Esta cuenta está desactivada");
        }

        return SesionResponse.from(usuario);
    }

    // Crea una cuenta nueva con rol de comprador y la contraseña cifrada
    public SesionResponse registrar(RegistroRequest datos) {
        if (datos == null || estaVacio(datos.nombre()) || estaVacio(datos.correo()) || estaVacio(datos.contrasena())) {
            throw new IllegalArgumentException("Nombre, correo y contraseña son obligatorios");
        }
        if (datos.contrasena().length() < 6) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 6 caracteres");
        }

        String correo = datos.correo().trim().toLowerCase();
        if (usuarioRepository.findByCorreo(correo).isPresent()) {
            throw new IllegalArgumentException("Ya existe una cuenta con el correo: " + correo);
        }

        Rol rol = rolRepository.findByNombre(ROL_POR_DEFECTO)
                .orElseThrow(() -> new IllegalArgumentException("No existe el rol: " + ROL_POR_DEFECTO));

        Usuario usuario = new Usuario();
        usuario.setNombre(datos.nombre().trim());
        usuario.setCorreo(correo);
        usuario.setTelefono(datos.telefono());
        usuario.setNivel(datos.nivel());
        usuario.setContrasena(passwordEncoder.encode(datos.contrasena()));
        usuario.setActivo(true);
        usuario.setFechaRegistro(LocalDateTime.now());
        usuario.setRol(rol);

        return SesionResponse.from(usuarioRepository.save(usuario));
    }

    private boolean estaVacio(String texto) {
        return texto == null || texto.isBlank();
    }
}
