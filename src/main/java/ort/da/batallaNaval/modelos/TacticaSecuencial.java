package ort.da.batallaNaval.modelos;
/**
 * Recorre el océano de izquierda a derecha y de abajo hacia arriba,
 * sin saltear celdas (p. 5). Queda implementada como ejemplo para las otras dos.
 */
public class TacticaSecuencial extends Tactica {

    public TacticaSecuencial() {
        super("Secuencial");
    }

    @Override
    public Celda elegirCelda(Oceano oceanoEnemigo) {
        for (int f = 0; f < oceanoEnemigo.getFilas(); f++) {
            for (int c = 0; c < oceanoEnemigo.getColumnas(); c++) {
                Celda celda = oceanoEnemigo.getCeldaSiExiste(f, c);
                if (!celda.fueDisparada()) {
                    return celda;
                }
            }
        }
        return null;
    }
}