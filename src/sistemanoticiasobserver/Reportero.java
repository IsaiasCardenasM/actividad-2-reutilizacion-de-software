package sistemanoticiasobserver;

/**
 * Productor de noticias. Solo conoce a la agencia: no sabe cuántos
 * suscriptores hay ni de qué tipo son.
 */
public class Reportero {

    private final String nombre;
    private final AgenciaNoticias agencia;

    public Reportero(String nombre, AgenciaNoticias agencia) {
        this.nombre = nombre;
        this.agencia = agencia;
    }

    public String getNombre() {
        return nombre;
    }

    /** Envía un titular a la agencia, que se encarga de difundirlo. */
    public void enviarNoticia(String titular) {
        agencia.recibirNoticia(new Noticia(nombre, titular));
    }
}
