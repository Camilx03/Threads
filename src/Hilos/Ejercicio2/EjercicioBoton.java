package Hilos.Ejercicio2;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

class Boton {
    public void click(Runnable accion) {
        try {
            System.out.println("Cargando...");
            Thread.sleep(3000);
            accion.run();
        } catch (InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

public class EjercicioBoton {
    static void main() {
        Boton miBoton = new Boton();
        System.out.println("Iniciando Boton...");

        miBoton.click(() -> {
            System.out.println("Accion ejecutada con exito!");
            System.out.println("Fecha Actula: " + LocalTime.now());
        });

        System.out.println("Terminando Boton...");
    }
}
