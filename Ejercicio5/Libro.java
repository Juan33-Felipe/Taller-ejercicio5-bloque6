package Ejercicio5;

public class Libro extends Publicacion {
    private int numeroPaginas;
    private int anioPublicacion;

    public Libro() {
        super();
        this.numeroPaginas = 0;
        this.anioPublicacion = 0;
    }

    public Libro(int numeroPaginas, int anioPublicacion) {
        this.numeroPaginas = numeroPaginas;
        this.anioPublicacion = anioPublicacion;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    @Override
    public String toString() {
        return "Libro [titulo=" + getTitulo() + 
               ", precio=" + getPrecio() + 
               ", numeroPaginas=" + numeroPaginas + 
               ", año=" + anioPublicacion + "]";
    }
}