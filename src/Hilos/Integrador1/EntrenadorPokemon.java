package Hilos.Integrador1;

import java.util.*;
import java.util.stream.Collectors;

public class EntrenadorPokemon {
    static void main() {
        List<Pokemon> pokemons = Arrays.asList(
                new Pokemon("Rowlet", "Planta",45),
                new Pokemon("Litten", "Fuego",60),
                new Pokemon("Popplio", "Agua",35),
                new Pokemon("Incineroar", "Fuego",40),
                new Pokemon("Primarina", "Agua",20),
                new Pokemon("Vikavolt", "Bicho",38)
        );

        System.out.println("--- Resultado del Entrenamiento ---\n");

        List<String> fuegoFuertes = pokemons.stream()
                .filter(p -> p.getTipo().equalsIgnoreCase("fuego") && p.getNivel() > 30)
                .map(n -> n.getNombre().toUpperCase())
                .toList();
        System.out.println("1. Tipo Fuego y nivel > 30: " + fuegoFuertes);

        double promedioNivel = pokemons.stream()
                .mapToInt(Pokemon::getNivel)
                .average()
                .orElse(0);
        System.out.println("2. Promedio de nivel del equipo: " + promedioNivel +" lvl");

        Map<String, List<Pokemon>> porTipo = pokemons.stream()
                .collect(Collectors.groupingBy(Pokemon::getTipo));
        System.out.println("3. Pokemon agrupados por tipo: ");
        porTipo.forEach((tipo, lista) -> System.out.println("- " + tipo + ": " + lista));

        Pokemon pokemonMax = pokemons.stream()
                .max(Comparator.comparingInt(Pokemon::getNivel))
                .orElse(null);
        System.out.println("4. Pokemon mas fuerte " + pokemonMax);
    }
}
