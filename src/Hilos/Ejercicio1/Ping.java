package Hilos.Ejercicio1;

public class Ping extends Thread{
    @Override
    public void run() {
        try {
            for(int i = 0; i < 10; i++){
                System.out.println("PING " + i);
                Thread.sleep(4000);
            }
            System.out.println("--- FIN HILO PING ---");
        } catch (InterruptedException e) {
            System.out.printf("Error en ping " + e.getMessage());
        }
    }
}
