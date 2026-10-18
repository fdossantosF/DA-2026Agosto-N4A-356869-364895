package ort.da.batallaNaval.modelos;

import lombok.Getter;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class JugadorHumano {
    @Getter
    private Oceano oceano;

    public JugadorHumano(int filas, int columnas) {
        this.oceano = new Oceano(filas, columnas);
    }

    /** Dispara a una celda del océano de la máquina. */
    public Disparo disparar(JugadorMaquina oponente, int fila, int columna) throws BatallaNavalException {
        Celda celda = oponente.getOceano().getCelda(fila, columna);
        if (celda == null) {
            throw new BatallaNavalException("La celda está fuera del océano");
        }
        return new Disparo(celda);
    }

    /**
     * Un jugador pierde cuando todos sus barcos están hundidos (p. 4). Se le
     * pregunta
     * a su propio océano, que conoce sus celdas.
     */
    public boolean estaDerrotado() {
        return oceano.todosLosBarcosHundidos();
    }

    public Oceano getOceano() {
        return oceano;
    }

    public void validarOceano(Flota flota) throws BatallaNavalException {
        oceano.validarTamanio();
        oceano.validarDensidad(flota);
    }
}
