package sistemanoticiasobserver;

/**
 * Dato que viaja del sujeto a los observadores.
 * Es inmutable: una vez creada no cambia, así que se puede compartir sin riesgo
 * entre todos los suscriptores.
 */
public final class Noticia {

    private final String autor;
    private final String titular;

    public Noticia(String autor, String titular) {
        this.autor = autor;
        this.titular = titular;
    }

    public String getAutor() {
        return autor;
    }

    public String getTitular() {
        return titular;
    }

    @Override
    public String toString() {
        return autor + " - " + titular;
    }
}
