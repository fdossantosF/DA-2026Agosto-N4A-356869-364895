package ort.da.batallaNaval.modelos;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class Celda {

    private int fila;
    private int columna;
    private Barco barco;
    private Disparo disparo;

    public Celda(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    /** Experto: la celda conoce su barco (null si es agua). */
    public boolean tieneBarco() {
        return barco != null;
    }

    public boolean fueDisparada() {
        return disparo != null;
    }

    /**
     * Experto: la celda es la que sabe si ya recibió un disparo, así que es ella
     * la que hace cumplir "no se puede disparar dos veces a la misma celda" (p. 4).
     */
    public void recibirDisparo(Disparo disparo) throws BatallaNavalException {
        if (fueDisparada()) {
            throw new BatallaNavalException("Esa celda ya fue disparada");
        }
        this.disparo = disparo;
        if (tieneBarco()) {
            barco.recibirDisparo();
        }
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public Barco getBarco() {
        return barco;
    }

    public void setBarco(Barco barco) {
        this.barco = barco;
    }

    public Disparo getDisparo() {
        return disparo;
    }
}