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

            TipoTactica secuencial = new TipoTactica("Secuencial");
            TipoTactica espiral = new TipoTactica("Espiral");
            TipoTactica cazaYAtaque = new TipoTactica("Caza y ataque");

            fachada.agregarTactica(secuencial);
            fachada.agregarTactica(espiral);
            fachada.agregarTactica(cazaYAtaque);

   
            fachada.agregarOrientacion(TipoOrientacion.HORIZONTAL);
            fachada.agregarOrientacion(TipoOrientacion.VERTICAL);

            // Batallas: una en cada estado (letra p. 5), con al menos dos barcos de
            // distinto tamaño.
            // Cantidades en el orden: portaaviones, acorazado, crucero, submarino,
            // destructor.
            // Coordenadas (fila, columna) desde 0, fila 0 abajo.
            // Siempre se posiciona el primer barco disponible (el más grande).

            // EN PREPARACIÓN, sin barcos posicionados
            fachada.crearBatalla("Midway", 8, 10, cazaYAtaque, flota(0, 1, 0, 2, 0));

            // EN COMBATE, con dos rondas jugadas
            // La máquina se posiciona al azar en iniciarCombate 
            Batalla coral = fachada.crearBatalla("Coral", 8, 8, espiral, flota(0, 1, 0, 1, 0));
            coral.posicionarBarco(3, 2, TipoOrientacion.HORIZONTAL); // acorazado (3,2) a (3,5)
            coral.posicionarBarco(6, 6, TipoOrientacion.VERTICAL); // submarino (6,6) y (7,6)
            coral.iniciarCombate();
            coral.jugarRonda(2, 1);
            coral.jugarRonda(2, 2);

            // GANADA
            // El humano y la máquina (Secuencial) disparan en el mismo orden: fila por fila desde (0,0).
            // Los barcos propios ocupan la ÚLTIMA fila, incluida la última celda (5,5), así que la
            // máquina los termina de hundir recién en su disparo 36. El humano dispara
            // primero en cada ronda y para entonces ya hundió todos los barcos enemigos, estén donde estén.
            Batalla trafalgar = fachada.crearBatalla("Trafalgar", 6, 6, secuencial, flota(0, 0, 1, 0, 1));
            trafalgar.posicionarBarco(5, 1, TipoOrientacion.HORIZONTAL); // crucero (5,1) a (5,3)
            trafalgar.posicionarBarco(5, 5, TipoOrientacion.HORIZONTAL); // destructor (5,5)
            trafalgar.iniciarCombate();
            for (int f = 0; f < 6; f++) {
                for (int c = 0; c < 6; c++) {
                    if (!trafalgar.esGanada()) {
                        trafalgar.jugarRonda(f, c);
                    }
                }
            }

            // PERDIDA
            // Los barcos propios ocupan la fila 0, donde dispara primero la máquina
            // (Secuencial):
            // los hunde en 5 rondas. El humano dispara en diagonal (0,0), (1,1), (2,2)...:
            // nunca
            // toca 3 celdas seguidas, así que no puede hundir el crucero enemigo y no puede
            // ganar.
            Batalla jutlandia = fachada.crearBatalla("Jutlandia", 6, 6, secuencial, flota(0, 0, 1, 0, 1));
            jutlandia.posicionarBarco(0, 0, TipoOrientacion.HORIZONTAL); // crucero (0,0) a (0,2)
            jutlandia.posicionarBarco(0, 4, TipoOrientacion.HORIZONTAL); // destructor (0,4)
            jutlandia.iniciarCombate();
            for (int i = 0; i < 6; i++) {
                if (!jutlandia.esPerdida()) {
                    jutlandia.jugarRonda(i, i);
                }
            }

        } catch (BatallaNavalException e) {
            System.out.println("Error al cargar datos de prueba " + e.getMessage());
        }
    }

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