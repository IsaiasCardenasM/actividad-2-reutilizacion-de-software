package sistemanoticiasobserver;

/**
 * Rol "Subject" del patrón Observador.
 * Define el contrato para gestionar suscriptores y notificarles los cambios.
 */
public interface Sujeto {

    /** Suscribe a un observador para que reciba las futuras noticias. */
    void agregarObservador(Observador observador);

    /** Da de baja a un observador; dejará de recibir noticias. */
    void eliminarObservador(Observador observador);

    /** Notifica la noticia a todos los observadores actualmente suscritos. */
    void notificarObservadores(Noticia noticia);
}
