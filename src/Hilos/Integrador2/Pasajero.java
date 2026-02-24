package Hilos.Integrador2;

public class Pasajero {
    private String nombre;
    private String destino;
    private int millas;

    public Pasajero(String nombre, String destino, int millas) {
        this.nombre = nombre;
        this.destino = destino;
        this.millas = millas;
    }

    public String getNombre() {return nombre;}
    public String getDestino() {return destino;}
    public int getMillas() {return millas;}
}
