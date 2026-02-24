package Hilos.Ejercicio3;

import java.util.Arrays;
import java.util.List;

public class EjercicioStreams {
    static void main() {
        List<String> nombres = Arrays.asList("Camilo", "Pedro", "Alberto", "Ana","","Maria","Javi");
        System.out.println("Nombres procesador:");

        nombres.stream()
                .filter(n -> n.startsWith("A"))
                .map(String::toUpperCase)
                .sorted()
                .forEach(System.out::println);
    }
}
