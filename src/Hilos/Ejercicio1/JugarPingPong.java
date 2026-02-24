package Hilos.Ejercicio1;

public class JugarPingPong {
    static void main() {
        System.out.printf("--- INICIO ---\n");

        Ping ping = new Ping();
        Pong pong = new Pong();

        ping.start();
        pong.start();
    }
}
