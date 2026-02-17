package org.devtaller.proyecto.service;

import org.devtaller.proyecto.model.Persona;
import org.devtaller.proyecto.repository.PersonaRepository;

import java.util.List;

public class PersonaService {

    private final PersonaRepository repo = new PersonaRepository();

    public Persona crearPersona(String nombre, int edad) {
        return repo.crear(nombre, edad);
    }

    public List<Persona> listarPersonas() {
        return repo.listar();
    }

    public boolean actualizarPersona(int id, String nuevoNombre, int nuevaEdad) {
        Persona p = repo.buscarPorId(id);
        if (p == null) return false;

        p.setNombre(nuevoNombre);
        p.setEdad(nuevaEdad);
        return true;
    }

    public boolean eliminarPersona(int id) {
        return repo.eliminar(id);
    }
}
