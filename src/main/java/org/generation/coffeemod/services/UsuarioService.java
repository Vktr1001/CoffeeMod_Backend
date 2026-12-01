package org.generation.coffeemod.services;

import org.generation.coffeemod.models.Rol;
import org.generation.coffeemod.models.Usuario;
import org.generation.coffeemod.repositories.RolRepository;
import org.generation.coffeemod.repositories.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, RolRepository rolRepository,
                          PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Cifra la contraseña con BCrypt (si ya viene cifrada, la deja igual)
    private String cifrar(String contrasena) {
        if (contrasena == null || contrasena.startsWith("$2")) {
            return contrasena;
        }
        return passwordEncoder.encode(contrasena);
    }


    public List<Usuario> getAllUsuarios() {
        return usuarioRepository.findAll();
    } // Traer todos los usuarios


    public Usuario getUsuarioById(Integer id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe el usuario con id: " + id));
    } // Buscar un usuario por id


    public Usuario addUsuario(Usuario usuario) {
        usuario.setId(null);

        if (usuario.getCorreo() != null) {
            Optional<Usuario> existente = usuarioRepository.findByCorreo(usuario.getCorreo());
            if (existente.isPresent()) {
                throw new IllegalArgumentException("Ya existe un usuario con el correo: " + usuario.getCorreo());
            }
        }

        if (usuario.getActivo() == null) {
            usuario.setActivo(true);
        }

        if (usuario.getFechaRegistro() == null) {
            usuario.setFechaRegistro(LocalDateTime.now());
        }

        Integer rolId = (usuario.getRol() != null) ? usuario.getRol().getId() : null;
        if (rolId == null) {
            throw new IllegalArgumentException("El id del rol es obligatorio");
        }

        Rol rol = rolRepository.findById(rolId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el rol con id: " + rolId));

        usuario.setRol(rol);
        usuario.setContrasena(cifrar(usuario.getContrasena()));
        return usuarioRepository.save(usuario);
    } // Guardar un usuario nuevo


    public Usuario updateUsuario(Integer id, Usuario datos) {
        Usuario usuario = getUsuarioById(id);

        if (datos.getNombre() != null) {
            usuario.setNombre(datos.getNombre());
        }
        if (datos.getCorreo() != null) {
            usuario.setCorreo(datos.getCorreo());
        }
        if (datos.getContrasena() != null) {
            usuario.setContrasena(cifrar(datos.getContrasena()));
        }
        if (datos.getTelefono() != null) {
            usuario.setTelefono(datos.getTelefono());
        }
        if (datos.getNivel() != null) {
            usuario.setNivel(datos.getNivel());
        }
        if (datos.getActivo() != null) {
            usuario.setActivo(datos.getActivo());
        }
        if (datos.getRol() != null && datos.getRol().getId() != null) {
            Rol rol = rolRepository.findById(datos.getRol().getId())
                    .orElseThrow(() -> new IllegalArgumentException("No existe el rol con id: " + datos.getRol().getId()));
            usuario.setRol(rol);
        }

        return usuarioRepository.save(usuario);
    } // Actualizar un usuario existente


    public Usuario deleteUsuario(Integer id) {
        Usuario usuario = getUsuarioById(id);
        usuarioRepository.delete(usuario);
        return usuario;
    } // Eliminar un usuario por id
}