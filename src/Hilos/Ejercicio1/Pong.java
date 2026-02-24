package Hilos.Ejercicio1;

public class Pong extends Thread {
    @Override
    public void run() {
        try {
            Thread.sleep(2000);
            for(int i = 0; i < 10; i++){
                System.out.println("PONG " + i);
                Thread.sleep(4000);
            }
            System.out.println("--- FIN HILO PONG ---");
        } catch (InterruptedException e) {
            System.out.printf("Error en pong " + e.getMessage());
        }
    }
}
