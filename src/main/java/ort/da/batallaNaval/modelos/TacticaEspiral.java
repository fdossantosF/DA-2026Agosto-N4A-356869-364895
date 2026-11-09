package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;

/**
 * Empieza en una celda central y avanza en espiral expansiva, como si el océano
 * fuese cuadrado (p. 5). Las posiciones de la espiral que caen fuera del océano
 * o ya fueron disparadas se saltean.
 */
public class TacticaEspiral extends Tactica {

    public TacticaEspiral() {
        super("Espiral");
    }

    @Override
    public Celda elegirCelda(Oceano oceanoEnemigo) {
        // Recorremos la espiral y devolvemos la primera celda que no fue disparada
        for (Celda celda : recorridoEnEspiral(oceanoEnemigo)) {
            if (!celda.fueDisparada()) {
                return celda;
            }
        }
        return null;
    }

    /** Todas las celdas del océano en orden de espiral, empezando por el centro. */
    private List<Celda> recorridoEnEspiral(Oceano oceano) {
        List<Celda> recorrido = new ArrayList<>();

        int fila = oceano.getFilas() / 2;
        int columna = oceano.getColumnas() / 2;
        agregarSiExiste(recorrido, oceano, fila, columna);

        // Orden de giro: derecha, abajo, izquierda, arriba
        int[][] direcciones = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
        int direccion = 0;

        // La espiral avanza 1, 1, 2, 2, 3, 3... celdas antes de cada giro
        int pasos = 1;
        while (recorrido.size() < oceano.getCantidadCeldas()) {
            for (int vez = 0; vez < 2; vez++) {
                for (int i = 0; i < pasos; i++) {
                    fila += direcciones[direccion][0];
                    columna += direcciones[direccion][1];
                    agregarSiExiste(recorrido, oceano, fila, columna);
                }
                direccion = (direccion + 1) % 4; // giramos
            }
            pasos++;
        }
        return recorrido;
    }

    /** Si el océano no es cuadrado, parte de la espiral cae afuera: esas posiciones se ignoran. */
    private void agregarSiExiste(List<Celda> recorrido, Oceano oceano, int fila, int columna) {
        Celda celda = oceano.getCeldaSiExiste(fila, columna);
        if (celda != null) {
            recorrido.add(celda);
        }
    }
}
