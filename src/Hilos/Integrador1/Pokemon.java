package Hilos.Integrador1;

public class Pokemon {
    String nombre;
    String tipo;
    int nivel;

    public Pokemon(String nombre, String tipo, int nivel) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivel = nivel;
    }

    public String getNombre() {return nombre;}
    public String getTipo() {return tipo;}
    public int getNivel() {return nivel;}

    @Override
    public String toString() {
        return nombre + " (Nivel " + nivel + ")";
    }
}
