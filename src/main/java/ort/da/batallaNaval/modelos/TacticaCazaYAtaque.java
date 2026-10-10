package ort.da.batallaNaval.modelos;
/**
 * Dos modos (p. 5):
 *  - Caza: dispara a celdas aleatorias hasta lograr un impacto.
 *  - Ataque: dispara a las celdas adyacentes al impacto hasta hundir el barco,
 *    y vuelve a Caza.
 *
 * A diferencia de las otras dos, esta táctica necesita recordar en qué modo está
 * y dónde fue el último impacto. Por eso cada Máquina debería tener su propia
 * instancia de esta táctica.
 */
public class TacticaCazaYAtaque extends Tactica {

    public TacticaCazaYAtaque() {
        super("Caza y ataque");
    }

    @Override
    public Celda elegirCelda(Oceano oceanoEnemigo) {
        // TODO: según el modo actual, elegir una celda aleatoria (caza)
        // o una adyacente al último impacto (ataque).
        return null;
    }
}