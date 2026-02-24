package Hilos.Integrador2;

import java.util.Arrays;
import java.util.List;

public class SistemaVuelos {
    static void main() {
        List<Pasajero> listaPasajeros = Arrays.asList(
                new Pasajero("Sofia", "Roma", 20000),
                new Pasajero("Maria", "Polonia", 15000),
                new Pasajero("Ana", "Madrid", 12000),
                new Pasajero("Pedro", "Londres", 8000),
                new Pasajero("Juan", "Paris", 5000)
        );

        System.out.println("=== Pasajeros con mas de 10.000 millas ===");
        listaPasajeros.stream()
                .filter(p -> p.getMillas() > 10000)
                .sorted((p1,p2) -> Integer.compare((int) p2.getMillas(), (int) p1.getMillas()))
                .forEach(p -> {
                    int bono = (int) (p.getMillas() * 1.10);
                    System.out.printf("Pasajero: %-8s -> %-9s | Millas: %-8d | Bono aplicado: %-7d%n", p.getNombre(),p.getDestino(),p.getMillas(),bono);
                });
    }
}