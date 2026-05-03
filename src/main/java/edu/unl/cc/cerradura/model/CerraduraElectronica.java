package edu.unl.cc.cerradura.model;

public class CerraduraElectronica {

    private Integer clave;
    private int intentosFallidos;
    private boolean bloqueada;

    public CerraduraElectronica() {
        this.clave = null;
        this.intentosFallidos = 0;
        this.bloqueada = false;
    }

    // Configurar clave (4 dígitos)
    public void configurarClave(Integer clave) {

        if (clave >= 1000 && clave <= 9999) {
            this.clave = clave;
            this.intentosFallidos = 0;
            this.bloqueada = false;
            System.out.println("Clave configurada correctamente.");
        } else {
            System.out.println("Error: la clave debe tener 4 dígitos.");
        }
    }

    // Validar clave
    public void validarClave(Integer intento) {

        if (clave == null) {
            System.out.println("Primero debe configurar la clave.");
            return;
        }

        if (bloqueada) {
            System.out.println("Sistema bloqueado.");
            return;
        }

        if (clave.equals(intento)) {
            System.out.println("Acceso permitido.");
            intentosFallidos = 0;
        } else {
            intentosFallidos++;
            System.out.println("Clave incorrecta. Intento " + intentosFallidos);

            if (intentosFallidos >= 3) {
                bloqueada = true;
                System.out.println("Sistema bloqueado por 3 intentos fallidos.");
            }
        }
    }

    public void mostrarEstado() {
        System.out.println("\n--- ESTADO ---");
        System.out.println("Clave configurada: " + (clave != null ? "SI" : "NO"));
        System.out.println("Intentos fallidos: " + intentosFallidos);
        System.out.println("Bloqueada: " + bloqueada);
    }
}