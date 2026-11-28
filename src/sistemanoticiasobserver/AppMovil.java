package sistemanoticiasobserver;

/** Rol "ConcreteObserver": envía la noticia como notificación a la app móvil. */
public class AppMovil implements Observador {

    @Override
    public void actualizar(Noticia noticia) {
        System.out.println("App - " + noticia.getTitular());
    }
}
