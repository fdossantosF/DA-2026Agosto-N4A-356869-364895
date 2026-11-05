package ort.da.batallaNaval.modelos;

import lombok.Getter;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class JugadorHumano {
    @Getter
    private Oceano oceano;
    private Flota flota = new Flota();

    public JugadorHumano(int filas, int columnas) throws BatallaNavalException {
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

    public boolean estaDerrotado() {
        return oceano.todosLosBarcosHundidos();
    }

    public Oceano getOceano() {
        return oceano;
    }

    public void validarOceano() throws BatallaNavalException {
        oceano.validarDensidad(flota);
    }

    public void agregarBarcos(TipoDeBarco tipo, int cantidad) throws BatallaNavalException {
        // if (cantidad < 0 || cantidad > 6) {
        // throw new BatallaNavalException(
        // "La cantidad de " + tipo.getNombre() + " debe estar entre 0 y 6");
        // }
        for (int i = 0; i < cantidad; i++) {
            flota.agregarBarco(new Barco(tipo));
        }
    }

    public void validarFlota() throws BatallaNavalException {
        flota.validarCantBarcos();
        oceano.validarDensidad(flota);
    }

    public void validarFlotaPosicionada() throws BatallaNavalException {
        if (!flota.flotaEstaPosicionada()) {
            throw new BatallaNavalException("Debe posicionar todos sus barcos primero");
        }
    }
}
