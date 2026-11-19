package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

public class Barco implements Comparable<Barco> {

    @Getter
    private TipoDeBarco tipo;
    @Getter
    private List<Celda> celdas = new ArrayList<>();
    @Getter
    private boolean hundido = false;

    public Barco(TipoDeBarco tipo) {
        this.tipo = tipo;
    }

    public int getTamanio() {
        return tipo.getTamanio();
    }

    public String getNombreBarco() {
        return this.tipo.getNombre();
    }

    public boolean estaPosicionado() {
        return !celdas.isEmpty();
    }

    /* el barco conoce sus celdas, entonces sabe cuantas partes siguen sanas. */
    public int getPartesSanas() {
        int impactadas = 0;
        for (Celda celda : celdas) {
            if (celda.fueDisparada()) {
                impactadas++;
            }
        }
        return getTamanio() - impactadas;
    }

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

    @Override
    public int compareTo(Barco otro) {
        return otro.getTamanio() - this.getTamanio();
    }
}