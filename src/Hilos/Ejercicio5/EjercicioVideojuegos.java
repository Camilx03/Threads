package Hilos.Ejercicio5;

import java.util.Arrays;
import java.util.List;

public class EjercicioVideojuegos {
    static void main() {
        List<String> juegos = Arrays.asList("Zelda","Doom","Halo","FIFA","Minecraft","Pong","Mario","Avatar","Cod");

        List<String> resultado = juegos.stream()
                .filter(n -> n.length() <= 4)
                .map(String::toLowerCase)
                .sorted()
                .toList();

        System.out.println("Lista final filtrada: " + resultado);
    }
}