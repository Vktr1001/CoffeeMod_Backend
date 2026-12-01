package org.generation.coffeemod.dto;

// Lo que manda el formulario de registro
public record RegistroRequest(String nombre, String correo, String telefono, String contrasena, String nivel) {
}
