package sistemanoticiasobserver;

import java.util.Scanner;

/**
 * Simulación del sistema de noticias: 4 reporteros y 3 tipos de suscriptor
 * (Web, TV y App móvil).
 *
 * Uso:
 *   java unir.noticias.Main                 -> simulación automática (demo)
 *   java unir.noticias.Main --interactivo   -> las noticias se escriben por teclado
 */
public class Main {

    public static void main(String[] args) {
        // 1. Sujeto
        AgenciaNoticias agencia = new AgenciaNoticias();

        // 2. Observadores concretos (los 3 tipos de salida) y suscripción
        Observador web = new PaginaWeb();
        Observador tv = new CanalTV();
        Observador app = new AppMovil();
        agencia.agregarObservador(web);
        agencia.agregarObservador(tv);
        agencia.agregarObservador(app);

        // 3. Los 4 reporteros
        Reportero[] reporteros = {
                new Reportero("Reportero 1", agencia),
                new Reportero("Reportero 2", agencia),
                new Reportero("Reportero 3", agencia),
                new Reportero("Reportero 4", agencia)
        };

        if (args.length > 0 && args[0].equals("--interactivo")) {
            modoInteractivo(reporteros);
        } else {
            modoDemo(agencia, reporteros, app);
        }
    }

    /** Simulación automática con noticias de ejemplo. */
    private static void modoDemo(AgenciaNoticias agencia, Reportero[] reporteros, Observador app) {
        reporteros[0].enviarNoticia("La bolsa ha caido");
        reporteros[2].enviarNoticia("El Real Madrid de nuevo gana la Champions");
        reporteros[1].enviarNoticia("El Gobierno aprueba una nueva ley de teletrabajo");
        reporteros[3].enviarNoticia("Lluvias intensas obligan a cortar la autopista");

        // Baja dinámica: la app móvil cancela su suscripción y deja de recibir noticias
        System.out.println();
        System.out.println(">>> La App movil cancela su suscripcion <<<");
        agencia.eliminarObservador(app);
        reporteros[0].enviarNoticia("El euro se estabiliza tras la jornada bursatil");
    }

    /** Entrada por teclado: se elige el reportero y se escribe el titular. */
    private static void modoInteractivo(Reportero[] reporteros) {
        Scanner teclado = new Scanner(System.in);
        while (true) {
            System.out.print("Reportero (1-" + reporteros.length + ", 0 para salir): ");
            if (!teclado.hasNextLine()) {
                break;
            }
            String opcion = teclado.nextLine().trim();
            if (opcion.equals("0")) {
                break;
            }
            int indice;
            try {
                indice = Integer.parseInt(opcion);
            } catch (NumberFormatException e) {
                System.out.println("Opcion no valida.");
                continue;
            }
            if (indice < 1 || indice > reporteros.length) {
                System.out.println("Opcion no valida.");
                continue;
            }
            System.out.print("Titular: ");
            if (!teclado.hasNextLine()) {
                break;
            }
            reporteros[indice - 1].enviarNoticia(teclado.nextLine().trim());
        }
        System.out.println("Fin de la simulacion.");
    }
}
