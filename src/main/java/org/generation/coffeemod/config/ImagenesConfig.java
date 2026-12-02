package org.generation.coffeemod.config;

import org.generation.coffeemod.controllers.ImagenController;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

// Sirve las fotos subidas: http://localhost:8080/uploads/nombre.jpg
@Configuration
public class ImagenesConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String carpeta = Paths.get(ImagenController.CARPETA).toAbsolutePath().normalize().toUri().toString();
        registry.addResourceHandler("/" + ImagenController.CARPETA + "/**")
                .addResourceLocations(carpeta);
    }
}
