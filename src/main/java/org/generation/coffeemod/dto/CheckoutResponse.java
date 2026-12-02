package org.generation.coffeemod.dto;

import java.math.BigDecimal;

// Respuesta al crear el pedido
public record CheckoutResponse(Integer pedidoId, BigDecimal total, String estado) {
}
