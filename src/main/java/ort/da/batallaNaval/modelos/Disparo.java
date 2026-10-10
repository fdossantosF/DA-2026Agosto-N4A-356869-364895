package ort.da.batallaNaval.modelos;
import ort.da.batallaNaval.enums.ResultadoDisparo;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

/**
 * Disparo
 */
public class Disparo {
private Jugador jugador;
    private Celda celda;
    private ResultadoDisparo resultado;

    public Disparo(Jugador jugador, Celda celda) throws BatallaNavalException {
        this.jugador = jugador;
        this.celda = celda;
        celda.recibirDisparo(this);
        this.resultado = calcularResultado();
    }

    private ResultadoDisparo calcularResultado() {
        if (!celda.estaOcupada()) {
            return ResultadoDisparo.AGUA;
        }
        if (celda.getBarco().estaHundido()) {
            return ResultadoDisparo.HUNDIDO;
        }
        return ResultadoDisparo.IMPACTO;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Celda getCelda() {
        return celda;
    }

    public ResultadoDisparo getResultado() {
        return resultado;
    }
}
