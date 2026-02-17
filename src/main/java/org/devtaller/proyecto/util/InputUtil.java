package org.devtaller.proyecto.util;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner sc = new Scanner(System.in);

    public static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);

            try {
                int numero = Integer.parseInt(sc.nextLine().trim());
                return numero;
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Entrada inválida. Debes ingresar un número entero.");
            }
        }
    }

    public static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }
}