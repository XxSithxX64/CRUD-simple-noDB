package org.devtaller.proyecto.repository;

import org.devtaller.proyecto.model.Persona;

import java.util.ArrayList;
import java.util.List;

public class PersonaRepository {

    private final List<Persona> personas = new ArrayList<>();
    private int contadorId = 1;

    public Persona crear(String nombre, int edad) {
        Persona p = new Persona(contadorId++, nombre, edad);
        personas.add(p);
        return p;
    }

    public List<Persona> listar() {
        return personas;
    }

    public Persona buscarPorId(int id) {
        return personas.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public boolean eliminar(int id) {
        return personas.removeIf(p -> p.getId() == id);
    }
}
