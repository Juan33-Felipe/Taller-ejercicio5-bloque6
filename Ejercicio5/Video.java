package Ejercicio5;

// Definido fuera para coincidir con el bloque <<enumeration>> del UML
enum TipoIdioma {
    ESPAÑOL, INGLES, PORTUGUES
}

public class Video extends Publicacion {
    private float duracionHoras;
    private TipoIdioma idioma;

    // 1. Constructor vacío
    public Video() {
        super();
        this.duracionHoras = 0.0f;
        this.idioma = TipoIdioma.ESPAÑOL;
    }

    // 2. Constructor con atributos propios
    public Video(float duracionHoras, TipoIdioma idioma) {
        this.duracionHoras = duracionHoras;
        this.idioma = idioma;
    }

 
    public Video(float duracionHoras, TipoIdioma idioma, String titulo, double precio) {
        super(titulo, precio);
        this.duracionHoras = duracionHoras;
        this.idioma = idioma;
    }

    public void operation() {
    }

    public float getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(float duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public TipoIdioma getIdioma() {
        return idioma;
    }

    public void setIdioma(TipoIdioma idioma) {
        this.idioma = idioma;
    }

    @Override
    public String toString() {
        return "Video [titulo=" + getTitulo() + ", precio=" + getPrecio() + 
               ", duracion=" + duracionHoras + ", idioma=" + idioma + "]";
    }
}