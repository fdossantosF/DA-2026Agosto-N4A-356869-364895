package ort.da.batallaNaval.modelos;

import java.util.List;

import lombok.Getter;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class JugadorHumano {
    @Getter
    private Oceano oceano;
    @Getter
    private Flota flota = new Flota();

    public JugadorHumano(int filas, int columnas) throws BatallaNavalException {
        this.oceano = new Oceano(filas, columnas);
    }

    /** Dispara a una celda del océano de la máquina. */
    public Disparo disparar(JugadorMaquina oponente, int fila, int columna) throws BatallaNavalException {
        Celda celda = oponente.getCeldaSiExiste(fila, columna);
        if (celda == null) {
            throw new BatallaNavalException("La celda está fuera del océano");
        }
        return new Disparo(celda);
    }

    public boolean estaDerrotado() {
        return oceano.todosLosBarcosHundidos();
    }

    public void agregarBarcos(TipoDeBarco tipo, int cantidad) throws BatallaNavalException {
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

    public List<Barco> getFlotaOrdenada() {
        return this.flota.getBarcosDisponiblesOrdenados();
    }

    public void posicionarBarco(int fila, int columna, TipoOrientacion to) throws BatallaNavalException {
        List<Barco> disponibles = flota.getBarcosDisponiblesOrdenados();
        if (disponibles.isEmpty()) {
            throw new BatallaNavalException("Todos los barcos ya fueron posicionados");
        }
        this.oceano.posicionar(disponibles.get(0), fila, columna, to);
    }

    public List<Celda> getCeldasConBarco() {
        return oceano.getCeldasConBarco();
    }

    public int getPartesSanas() {
        return flota.getPartesSanas();
    }

    public int getTamanioFlota() {
        return flota.getTamanioTotal();
    }

    public int getAncho() {
        return oceano.getColumnas();
    }

    public int getAlto() {
        return oceano.getFilas();
    }

    public List<Celda> getCeldasDisparadas() {
        return oceano.getCeldasDisparadas();
    }
}
