package edu.unl.cc.cerradura.view;
import edu.unl.cc.cerradura.model.CerraduraElectronica;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CerraduraElectronica cerradura = new CerraduraElectronica();

        int opcion = 0;

        do {
            System.out.println("\n--- MENÚ CERRADURA ---");
            System.out.println("1. Configurar clave");
            System.out.println("2. Ingresar clave");
            System.out.println("3. Ver estado");
            System.out.println("4. Salir");
            System.out.print("Opción: ");

            String entrada = sc.nextLine();

            // Condición para no aceptar letras
            if (!entrada.matches("\\d+")) {
                System.out.println("Error: ingrese solo números.");
                continue;
            }

            opcion = Integer.parseInt(entrada);

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese clave de 4 dígitos: ");
                    String claveStr = sc.nextLine();

                    if (claveStr.matches("\\d{4}")) {
                        Integer clave = Integer.parseInt(claveStr);
                        cerradura.configurarClave(clave);
                    } else {
                        System.out.println("Error: la clave debe tener 4 dígitos.");
                    }
                    break;

                case 2:
                    System.out.print("Ingrese clave: ");
                    String intentoStr = sc.nextLine();

                    if (intentoStr.matches("\\d+")) {
                        Integer intento = Integer.parseInt(intentoStr);
                        cerradura.validarClave(intento);
                    } else {
                        System.out.println("Error: entrada inválida.");
                    }
                    break;

                case 3:
                    cerradura.mostrarEstado();
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 4);

        sc.close();
    }
}