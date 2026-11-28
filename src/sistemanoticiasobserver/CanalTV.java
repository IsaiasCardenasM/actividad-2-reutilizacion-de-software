package sistemanoticiasobserver;

/** Rol "ConcreteObserver": emite la noticia en el canal de noticias de TV. */
public class CanalTV implements Observador {

    @Override
    public void actualizar(Noticia noticia) {
        System.out.println("TV - " + noticia.getTitular());
    }
}
