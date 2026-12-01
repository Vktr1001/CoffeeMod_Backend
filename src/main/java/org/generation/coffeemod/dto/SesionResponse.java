package org.generation.coffeemod.dto;

import org.generation.coffeemod.models.Usuario;

// Lo que regresa la API al iniciar sesión o registrarse (sin la contraseña)
public record SesionResponse(Integer id, String nombre, String correo, String rol) {

    public static SesionResponse from(Usuario usuario) {
        String rol = usuario.getRol() != null ? usuario.getRol().getNombre() : null;
        return new SesionResponse(usuario.getId(), usuario.getNombre(), usuario.getCorreo(), rol);
    }
}
