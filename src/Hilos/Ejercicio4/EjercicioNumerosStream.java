package Hilos.Ejercicio4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EjercicioNumerosStream {
    static void main() {
        List<Integer> numeros = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        List<Integer> resultado = numeros.stream()
                .filter(n -> n%2 ==0)
                .map(n -> n * n)
                .sorted() //Comparator.reverseOrder() para ordenar de mayor a menor
                .toList();

        System.out.println("Lista original: " + numeros);
        System.out.println("Resultado: " + resultado);
    }
}
