package ort.da.batallaNaval.modelos;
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
        // TODO: generar la espiral desde el centro y devolver la primera celda
        // que esté dentro del océano y no haya sido disparada.
        return null;
    }
}