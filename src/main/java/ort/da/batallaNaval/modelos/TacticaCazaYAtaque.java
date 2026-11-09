package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Dos modos (p. 5):
 *  - Caza: dispara a celdas aleatorias hasta lograr un impacto.
 *  - Ataque: dispara a las celdas adyacentes al impacto hasta hundir el barco,
 *    y vuelve a Caza.
 *
 * El modo no se guarda: se deduce mirando el océano. Si hay un barco tocado
 * que todavía no se hundió, estamos en Ataque; si no, en Caza.
 */
public class TacticaCazaYAtaque extends Tactica {

    public TacticaCazaYAtaque() {
        super("Caza y ataque");
    }

    @Override
    public Celda elegirCelda(Oceano oceanoEnemigo) {
        // ATAQUE: disparamos al lado de algún impacto de un barco que sigue a flote
        for (Celda impacto : impactosSinHundir(oceanoEnemigo)) {
            for (Celda vecina : vecinas(oceanoEnemigo, impacto)) {
                if (vecina != null && !vecina.fueDisparada()) {
                    return vecina;
                }
            }
        }

        // CAZA: no hay barcos tocados, disparamos al azar
        List<Celda> libres = oceanoEnemigo.getCeldasNoDisparadas();
        if (libres.isEmpty()) {
            return null;
        }
        return libres.get(new Random().nextInt(libres.size()));
    }

    /** Celdas disparadas que le pegaron a un barco que todavía no se hundió. */
    private List<Celda> impactosSinHundir(Oceano oceano) {
        List<Celda> impactos = new ArrayList<>();
        for (int f = 0; f < oceano.getFilas(); f++) {
            for (int c = 0; c < oceano.getColumnas(); c++) {
                Celda celda = oceano.getCeldaSiExiste(f, c);
                if (celda.fueDisparada() && celda.tieneBarco() && !celda.getBarco().isHundido()) {
                    impactos.add(celda);
                }
            }
        }
        return impactos;
    }

    /** Arriba, abajo, izquierda y derecha (null si cae fuera del océano). */
    private Celda[] vecinas(Oceano oceano, Celda celda) {
        int f = celda.getFila();
        int c = celda.getColumna();
        return new Celda[] {
                oceano.getCeldaSiExiste(f - 1, c),
                oceano.getCeldaSiExiste(f + 1, c),
                oceano.getCeldaSiExiste(f, c - 1),
                oceano.getCeldaSiExiste(f, c + 1)
        };
    }
}
