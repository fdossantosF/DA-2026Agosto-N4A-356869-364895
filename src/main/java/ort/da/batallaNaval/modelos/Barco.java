package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;

/**
 * Barco
 */
public class Barco {

    private TipoDeBarco tipo;
    private List<Celda> celdas = new ArrayList<>();
    private boolean hundido = false;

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

    /**
     * Experto: el barco se entera de que le dispararon a una de sus celdas y él mismo
     * actualiza si quedó hundido (sin partes sanas, p. 4). Nadie de afuera lo setea.
     */
    public void recibirDisparo() {
        if (getPartesSanas() == 0) {
            hundido = true;
        }
    }

    public boolean isHundido() {
        return hundido;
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