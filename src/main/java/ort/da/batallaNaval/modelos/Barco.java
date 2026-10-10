package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;

/**
 * Barco
 */
public class Barco {

    private TipoDeBarco tipo;
    private List<Celda> celdas = new ArrayList<>();

    public Barco(TipoDeBarco tipo) {
        this.tipo = tipo;
    }

    public int getTamanio() {
        return tipo.getTamanio();
    }

    public boolean estaPosicionado() {
        return !celdas.isEmpty();
    }

    /** Experto: el barco conoce sus celdas, entonces sabe cuántas partes siguen sanas. */
    public int getPartesSanas() {
        int sanas = 0;
        for (Celda celda : celdas) {
            if (!celda.fueDisparada()) {
                sanas++;
            }
        }
        return sanas;
    }

    /** Un barco posicionado está hundido cuando no le quedan partes sanas (p. 4). */
    public boolean estaHundido() {
        return estaPosicionado() && getPartesSanas() == 0;
    }

    public void agregarCelda(Celda celda) {
        celdas.add(celda);
        celda.setBarco(this);
    }

    public TipoDeBarco getTipo() {
        return tipo;
    }

    public List<Celda> getCeldas() {
        return celdas;
    }
}