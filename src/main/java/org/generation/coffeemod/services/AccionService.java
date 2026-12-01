package org.generation.coffeemod.services;

import org.generation.coffeemod.models.Accion;
import org.generation.coffeemod.repositories.AccionRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AccionService {
    //inyeccion de repository
    private final AccionRepository accionRepository;

    //el nombre debe ser igual al la clase
    public AccionService(AccionRepository accionRepository){
        this.accionRepository=accionRepository;
    }

    //listar lo del repositorio
    public List<Accion> listar(){
        return accionRepository.findAll();
    }
    //obtener accion por id
    public Accion obtener(Integer id){
        return accionRepository.findById(id).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Accion no encontrada: " + id));
    }

    //crear la accion (el tipo de accion)
    public Accion crear(Accion accion) {
        //almacena la palabra y la cambia por una pas "limpia" y la almacena en nombre
        String nombre = normalizar(accion.getNombre());
        /*
        si la accion no existe por nombre lanza una excepcion de estatus http de tipo conflict
         */
        if (accionRepository.existsByNombre(nombre)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La acción ya existe: " + nombre);
        }
        //crea una variable llamada nueva para actualizar el tipo de accion
        Accion nueva = new Accion();
        nueva.setNombre(nombre);
        //retorna la accion nueva actualizada del repositorio de accionRepository
        return accionRepository.save(nueva);
    }

    //cambia el nombre de una etiqueta que ya existe
    public Accion actualizar(Integer id, Accion datos) {
        //busca en el bd la accion co ese id
        Accion existente = obtener(id);
        // almacena la palabra y la cambia por una pas "limpia" y la almacena en nombre
        String nombre = normalizar(datos.getNombre());
        //evita nombres repetidos
        if (!nombre.equals(existente.getNombre()) && accionRepository.existsByNombre(nombre)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La acción ya existe: " + nombre);
        }
        //le cambia el nombre al objeto
        existente.setNombre(nombre);
        //retorna la accion nueva actualizada
        return accionRepository.save(existente);
    }

    //eliminar accion
    public void eliminar(Integer id) {
        //busca en el bd la accion co ese id
        Accion existente = obtener(id);
        //intenta eliminar la accion del repository existente
        try {
            accionRepository.delete(existente);
            //sincroniza los cambios pendientes en la memoria con la bd
            accionRepository.flush(); // fuerza a detectar la FK aquí mismo
            //Captura la excepción que lanza Spring Data cuando se viola una regla
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar: la acción ya se usa en la bitácora");
        }
    }

    // Usado por BitacoraService más adelante
    public Accion buscarPorNombre(String nombre) {
        return accionRepository.findByNombre(nombre).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Acción no encontrada: " + nombre));
    }

    private String normalizar(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre es obligatorio");
        }
        String limpio = nombre.trim().toUpperCase();
        if (limpio.length() > 30) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre no puede pasar de 30 caracteres");
        }
        return limpio;
    }

}
