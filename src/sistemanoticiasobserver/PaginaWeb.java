package sistemanoticiasobserver;

/** Rol "ConcreteObserver": publica la noticia en la página web. */
public class PaginaWeb implements Observador {

    @Override
    public void actualizar(Noticia noticia) {
        System.out.println("Web - " + noticia.getTitular());
    }
}
