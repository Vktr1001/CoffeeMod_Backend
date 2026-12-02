package org.generation.coffeemod.controllers;

import org.generation.coffeemod.dto.CheckoutRequest;
import org.generation.coffeemod.dto.CheckoutResponse;
import org.generation.coffeemod.services.CheckoutService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/coffeemod/checkout")
public class CheckoutController {

    private final CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    // POST /coffeemod/checkout -> 201 con el número de pedido, o 400 si falta algo o no hay stock
    @PostMapping
    public ResponseEntity<CheckoutResponse> confirmar(@RequestBody CheckoutRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(checkoutService.confirmar(datos));
    }
}
