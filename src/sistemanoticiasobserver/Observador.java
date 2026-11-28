package sistemanoticiasobserver;

/**
 * Rol "Observer" del patrón Observador.
 * Todo suscriptor interesado en recibir noticias debe implementar esta interfaz.
 */
public interface Observador {

    /**
     * Método que invoca el sujeto cuando hay una noticia nueva (modelo "push":
     * el sujeto envía directamente los datos de la noticia).
     *
     * @param noticia la noticia recién publicada
     */
    void actualizar(Noticia noticia);
}
