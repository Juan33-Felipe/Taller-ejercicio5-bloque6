package Ejercicio5;

public class Disco extends Publicacion {
    private float duracionMinutos;

    // 1. Constructor vacío: +Disco()
    public Disco() {
        super();
        this.duracionMinutos = 0.0f;
    }

    public Disco(float duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public Disco(float duracionMinutos, String titulo, double precio) {
        super(titulo, precio);
        this.duracionMinutos = duracionMinutos;
    }

    public float getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(float duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    @Override
    public String toString() {
        return "Disco [titulo=" + getTitulo() + 
               ", precio=" + getPrecio() + 
               ", duracionMinutos=" + duracionMinutos + "]";
    }
}
