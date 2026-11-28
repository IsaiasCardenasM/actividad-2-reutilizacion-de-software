package sistemanoticiasobserver;

import java.util.ArrayList;
import java.util.List;

/**
 * Rol "ConcreteSubject": es el bloque "Noticias" de la Figura 1 del enunciado.
 * Recibe las noticias de los reporteros y las difunde a los suscriptores
 * sin conocer su tipo concreto (solo conoce la interfaz {@link Observador}).
 */
public class AgenciaNoticias implements Sujeto {

    private final List<Observador> observadores = new ArrayList<>();

    @Override
    public void agregarObservador(Observador observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    @Override
    public void eliminarObservador(Observador observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(Noticia noticia) {
        // Se itera sobre una copia para que un observador pueda darse de baja
        // durante la notificación sin provocar ConcurrentModificationException.
        for (Observador observador : new ArrayList<>(observadores)) {
            observador.actualizar(noticia);
        }
    }

    /**
     * Punto de entrada de las noticias: lo usan los reporteros.
     * Registra la recepción y dispara la notificación a los suscriptores.
     */
    public void recibirNoticia(Noticia noticia) {
        System.out.println("Esperando noticia: " + noticia);
        notificarObservadores(noticia);
    }
}
