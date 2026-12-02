package org.generation.coffeemod.controllers;

import org.generation.coffeemod.dto.LoginRequest;
import org.generation.coffeemod.dto.RegistroRequest;
import org.generation.coffeemod.dto.SesionResponse;
import org.generation.coffeemod.services.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/coffeemod/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // POST /coffeemod/auth/login  -> 200 con los datos de la sesión o 401
    @PostMapping("/login")
    public ResponseEntity<SesionResponse> login(@RequestBody LoginRequest datos) {
        return ResponseEntity.ok(authService.login(datos));
    }

    // POST /coffeemod/auth/registro  -> 201 con la sesión del usuario nuevo o 400
    @PostMapping("/registro")
    public ResponseEntity<SesionResponse> registro(@RequestBody RegistroRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registrar(datos));
    }
}
