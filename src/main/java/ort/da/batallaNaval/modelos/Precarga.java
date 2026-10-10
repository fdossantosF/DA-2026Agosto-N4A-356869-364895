package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.enums.Orientacion;
import ort.da.batallaNaval.excepciones.BatallaNavalException;
import ort.da.batallaNaval.enums.ResultadoDisparo;
import java.util.ArrayList;
import java.util.List;

/**
 * Datos precargados (p. 4-5) y el único SistemaBatallas de la aplicación.
 *
 * Idea central: la precarga NO arma los objetos "a mano" ni usa setEstado. Usa los mismos
 * métodos que va a usar el usuario (crearBatalla, posicionar, iniciarCombate, jugarRonda).
 * Así cada batalla precargada pasa por todas las validaciones del dominio y su estado
 * es el resultado real del juego: si un dato está mal, salta una BatallaNavalException.
 *
 * PROVISORIO: el "static" es solo para que todos los presentadores usen el mismo sistema.
 * Cuando vean Fachada, ese acceso pasa a ser la Fachada y esta clase queda solo para cargar.
 */
public class Precarga {

    private static SistemaBatallas sistema;

    public static SistemaBatallas getSistema() {
        if (sistema == null) {
            sistema = new SistemaBatallas();
            cargarTiposDeBarco();
            cargarTacticas();
            cargarBatallas();
        }
        return sistema;
    }

    /** p. 4-5. Ordenados de mayor a menor, como la lista de "barcos disponibles" (p. 8). */
    private static void cargarTiposDeBarco() {
        sistema.agregarTipoDeBarco(new TipoDeBarco("Portaaviones", 5));
        sistema.agregarTipoDeBarco(new TipoDeBarco("Acorazado", 4));
        sistema.agregarTipoDeBarco(new TipoDeBarco("Crucero", 3));
        sistema.agregarTipoDeBarco(new TipoDeBarco("Submarino", 2));
        sistema.agregarTipoDeBarco(new TipoDeBarco("Destructor", 1));
    }

    /** p. 5. Las posiciones en la lista importan: crearBatalla recibe el índice de la táctica. */
    private static void cargarTacticas() {
        sistema.agregarTactica(new TacticaSecuencial());   // 0
        sistema.agregarTactica(new TacticaEspiral());      // 1
        sistema.agregarTactica(new TacticaCazaYAtaque());  // 2
    }

    /**
     * Una batalla en cada estado (p. 5). Cada una en su propio try: si una falla,
     * se informa cuál y las demás se cargan igual.
     */
    private static void cargarBatallas() {
        try {
            cargarEnPreparacion();
        } catch (BatallaNavalException e) {
            System.out.println("Precarga 'En preparación': " + e.getMessage());
        }
        try {
            cargarEnCombate();
        } catch (BatallaNavalException e) {
            System.out.println("Precarga 'En combate': " + e.getMessage());
        }
        try {
            cargarGanada();
        } catch (BatallaNavalException e) {
            System.out.println("Precarga 'Ganada': " + e.getMessage());
        }
        try {
            cargarPerdida();
        } catch (BatallaNavalException e) {
            System.out.println("Precarga 'Perdida': " + e.getMessage());
        }
    }

    /**
     * Cantidades de cada tipo, en el orden de cargarTiposDeBarco():
     * Portaaviones, Acorazado, Crucero, Submarino, Destructor.
     */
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

    /** "En preparación - sin barcos posicionados" (p. 5). 1 acorazado y 2 submarinos. */
    private static void cargarEnPreparacion() throws BatallaNavalException {
        sistema.crearBatalla("Midway", 8, 10, 2, flota(0, 1, 0, 2, 0));
    }

    /**
     * En combate, con dos rondas jugadas. Océano 8x8, 1 acorazado y 1 submarino.
     * El índice de barco es el orden de la flota: 0 = acorazado, 1 = submarino.
     */
    private static void cargarEnCombate() throws BatallaNavalException {
        Batalla batalla = sistema.crearBatalla("Coral", 8, 8, 0, flota(0, 1, 0, 1, 0));
        batalla.getHumano().posicionar(0, 3, 2, Orientacion.HORIZONTAL);
        batalla.getHumano().posicionar(1, 6, 6, Orientacion.VERTICAL);
        batalla.getMaquina().posicionar(0, 1, 1, Orientacion.VERTICAL);
        batalla.getMaquina().posicionar(1, 6, 4, Orientacion.HORIZONTAL);
        batalla.iniciarCombate();
        batalla.jugarRonda(2, 1);   // impacto al acorazado enemigo
        batalla.jugarRonda(2, 2);   // agua
    }

    /**
     * Ganada: el humano hunde los dos barcos enemigos en 4 rondas. Océano 6x6,
     * 1 crucero (índice 0) y 1 destructor (índice 1).
     * La máquina usa Secuencial: dispara (0,0), (0,1), (0,2) y no llega a los barcos propios.
     */
    private static void cargarGanada() throws BatallaNavalException {
        Batalla batalla = sistema.crearBatalla("Trafalgar", 6, 6, 0, flota(0, 0, 1, 0, 1));
        batalla.getHumano().posicionar(0, 5, 3, Orientacion.HORIZONTAL);
        batalla.getHumano().posicionar(1, 3, 0, Orientacion.HORIZONTAL);
        batalla.getMaquina().posicionar(0, 4, 0, Orientacion.HORIZONTAL);
        batalla.getMaquina().posicionar(1, 2, 4, Orientacion.HORIZONTAL);
        batalla.iniciarCombate();
        batalla.jugarRonda(4, 0);
        batalla.jugarRonda(4, 1);
        batalla.jugarRonda(4, 2);   // crucero enemigo hundido
        batalla.jugarRonda(2, 4);   // destructor hundido: flota enemiga hundida, la máquina no dispara
    }

    /**
     * Perdida: el humano tira 5 veces al agua y la máquina (Secuencial) recorre la fila 0,
     * justo donde están los barcos propios. Océano 6x6, 1 crucero y 1 destructor.
     */
    private static void cargarPerdida() throws BatallaNavalException {
        Batalla batalla = sistema.crearBatalla("Jutlandia", 6, 6, 0, flota(0, 0, 1, 0, 1));
        batalla.getHumano().posicionar(0, 0, 0, Orientacion.HORIZONTAL);
        batalla.getHumano().posicionar(1, 0, 4, Orientacion.HORIZONTAL);
        batalla.getMaquina().posicionar(0, 5, 0, Orientacion.HORIZONTAL);
        batalla.getMaquina().posicionar(1, 3, 5, Orientacion.HORIZONTAL);
        batalla.iniciarCombate();
        for (int columna = 0; columna < 5; columna++) {
            batalla.jugarRonda(0, columna);   // agua; en la 5ª ronda la máquina hunde el destructor
        }
    }
}
