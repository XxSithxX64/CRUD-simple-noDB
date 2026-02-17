package org.devtaller.proyecto;

import org.devtaller.proyecto.service.PersonaService;
import org.devtaller.proyecto.util.InputUtil;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final PersonaService service = new PersonaService();

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n=== CRUD Profesional ===");
            System.out.println("1. Crear persona");
            System.out.println("2. Listar personas");
            System.out.println("3. Actualizar persona");
            System.out.println("4. Eliminar persona");
            System.out.println("5. Salir");

            opcion = InputUtil.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> crear();
                case 2 -> listar();
                case 3 -> actualizar();
                case 4 -> eliminar();
                case 5 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 5);
    }

    private static void crear() {
        String nombre = InputUtil.leerTexto("Nombre: ");
        int edad = InputUtil.leerEntero("Edad: ");
        service.crearPersona(nombre, edad);
        System.out.println("Persona creada.");
    }

    private static void listar() {
        service.listarPersonas().forEach(System.out::println);
    }

    private static void actualizar() {
        int id = InputUtil.leerEntero("ID a actualizar: ");
        String nombre = InputUtil.leerTexto("Nuevo nombre: ");
        int edad = InputUtil.leerEntero("Nueva edad: ");

        if (service.actualizarPersona(id, nombre, edad))
            System.out.println("Actualizado.");
        else
            System.out.println("No existe.");
    }

    private static void eliminar() {
        int id = InputUtil.leerEntero("ID a eliminar: ");
        if (service.eliminarPersona(id))
            System.out.println("Eliminado.");
        else
            System.out.println("No existe.");
    }
}
