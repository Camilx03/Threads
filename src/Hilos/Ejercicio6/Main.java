package Hilos.Ejercicio6;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    static void main() {
        Map<String, String> mapaPaises = new HashMap<>();

        mapaPaises.put("España", "Madrid");
        mapaPaises.put("Argentina", "Buenos Aires");
        mapaPaises.put("Mexico", "Ciudad de Mexico");
        mapaPaises.put("Francia", "Paris");
        mapaPaises.put("Japon", "Tokio");

        System.out.println("--- Lista de Paises y Capitales ---");
        mapaPaises.forEach((pais,capital) -> System.out.println(pais +  ": " + capital));
        System.out.println("-------------------------------------\n");

        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del pais para saber su capita: ");
        String busqueda = sc.nextLine();

        if (mapaPaises.containsKey(busqueda)) {
            System.out.println("La capital de " + busqueda + " es: " + mapaPaises.get(busqueda));
        }else {
            System.out.println("Lo siento, el pais '" + busqueda + "' no existe");
        }

        sc.close();
    }
}
