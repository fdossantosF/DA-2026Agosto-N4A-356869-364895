package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;
import java.util.ArrayList;
import java.util.List;

/**
 * Datos de prueba (p. 4-5). Se cargan a través de la Fachada, que solo delega:
 * la Fachada no guarda datos, los guarda el SistemaBatallas.
 *
 * Idea central: los datos de prueba NO arman los objetos "a mano" ni usan
 * setEstado. Usan
 * los mismos métodos que va a usar el usuario (crearBatalla, posicionar,
 * iniciarCombate,
 * jugarRonda). Así cada batalla pasa por todas las validaciones del dominio y
 * su estado
 * es el resultado real del juego: si un dato está mal, salta una
 * BatallaNavalException.
 */
public class DatosPrueba {
      public static void cargarDatos() {
        Fachada fachada = Fachada.getInstancia();

        try {
            // Tipos de barco (p. 4)
            TipoDeBarco portaaviones = new TipoDeBarco("Portaaviones", 5);
            TipoDeBarco acorazado = new TipoDeBarco("Acorazado", 4);
            TipoDeBarco crucero = new TipoDeBarco("Crucero", 3);
            TipoDeBarco submarino = new TipoDeBarco("Submarino", 2);
            TipoDeBarco destructor = new TipoDeBarco("Destructor", 1);

            fachada.agregarTipoDeBarco(portaaviones);
            fachada.agregarTipoDeBarco(acorazado);
            fachada.agregarTipoDeBarco(crucero);
            fachada.agregarTipoDeBarco(submarino);
            fachada.agregarTipoDeBarco(destructor);

            // Tácticas (p. 5)
            TipoTactica secuencial = new TipoTactica("Secuencial");
            TipoTactica espiral = new TipoTactica("Espiral");
            TipoTactica cazaYAtaque = new TipoTactica("Caza y ataque");
            fachada.agregarTactica(secuencial);
            fachada.agregarTactica(espiral);
            fachada.agregarTactica(cazaYAtaque);

            // Orientaciones (igual que los TipoEstado en la Agenda: constantes static
            // que se agregan al sistema para que la vista las pueda listar)
            fachada.agregarOrientacion(TipoOrientacion.HORIZONTAL);
            fachada.agregarOrientacion(TipoOrientacion.VERTICAL);

            // Batallas: al menos una en cada estado (p. 5), con al menos dos barcos
            // de distinto tamaño.
            // Cantidades en el orden de los tipos:
            // Portaaviones, Acorazado, Crucero, Submarino, Destructor.

            // --- En preparación, sin barcos posicionados ---
            // Océano 10 horizontales x 8 verticales. 1 acorazado y 2 submarinos.
            fachada.crearBatalla("Midway", 8, 10, cazaYAtaque, flota(0, 1, 0, 2, 0));

        } catch (BatallaNavalException e) {
            System.out.println("Error al cargar datos de prueba " + e.getMessage());
        }
    }

    /** Arma la lista de cantidades en el orden de los tipos de barco. */
    private static List<Integer> flota(int portaaviones, int acorazados, int cruceros,
            int submarinos, int destructores) {
        List<Integer> cantidades = new ArrayList<>();
        cantidades.add(portaaviones);
        cantidades.add(acorazados);
        cantidades.add(cruceros);
        cantidades.add(submarinos);
        cantidades.add(destructores);
        return cantidades;
    }
}