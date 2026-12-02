package org.generation.coffeemod.dto;

import java.util.List;

// Lo que manda la página del carrito al confirmar la compra
public record CheckoutRequest(Integer usuarioId, DireccionEnvio direccion, List<Item> items) {

    public record Item(Integer productoId, Integer cantidad) {
    }

    public record DireccionEnvio(String estado, String ciudad, String colonia, String calle,
                                 String numeroExterior, String numeroInterior, String codigoPostal) {
    }
}
