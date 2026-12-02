package org.generation.coffeemod.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

// Recibe la foto de un producto desde el panel de admin y la guarda en la carpeta uploads/
// La base de datos solo guarda el link que regresa este endpoint
@RestController
@RequestMapping("/coffeemod/productos/imagen")
public class ImagenController {

    public static final String CARPETA = "uploads";
    private static final long MAX_BYTES = 5L * 1024 * 1024; // 5 MB
    private static final Set<String> EXTENSIONES = Set.of("jpg", "jpeg", "png", "webp", "gif");

    // POST /coffeemod/productos/imagen (multipart/form-data, campo "imagen") -> 201 { "url": "..." }
    @PostMapping
    public ResponseEntity<Map<String, String>> subir(@RequestParam("imagen") MultipartFile archivo) throws IOException {
        if (archivo == null || archivo.isEmpty()) {
            throw new IllegalArgumentException("Selecciona una imagen");
        }
        if (archivo.getSize() > MAX_BYTES) {
            throw new IllegalArgumentException("La imagen no puede pesar más de 5 MB");
        }
        String tipo = archivo.getContentType();
        if (tipo == null || !tipo.startsWith("image/")) {
            throw new IllegalArgumentException("El archivo debe ser una imagen");
        }

        String original = archivo.getOriginalFilename() == null ? "" : archivo.getOriginalFilename();
        int punto = original.lastIndexOf('.');
        String extension = punto >= 0 ? original.substring(punto + 1).toLowerCase(Locale.ROOT) : "";
        if (!EXTENSIONES.contains(extension)) {
            throw new IllegalArgumentException("Formato no permitido. Usa JPG, PNG, WEBP o GIF");
        }

        // Nombre único para que dos fotos con el mismo nombre no se pisen
        String nombre = UUID.randomUUID() + "." + extension;
        Path carpeta = Paths.get(CARPETA).toAbsolutePath().normalize();
        Files.createDirectories(carpeta);
        Files.copy(archivo.getInputStream(), carpeta.resolve(nombre), StandardCopyOption.REPLACE_EXISTING);

        String url = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/" + CARPETA + "/")
                .path(nombre)
                .toUriString();

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("url", url));
    }
}
