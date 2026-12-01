package org.generation.coffeemod.exceptions;

// Se lanza cuando el correo o la contraseña no coinciden (responde 401)
public class CredencialesInvalidasException extends RuntimeException {

    public CredencialesInvalidasException(String mensaje) {
        super(mensaje);
    }
}
