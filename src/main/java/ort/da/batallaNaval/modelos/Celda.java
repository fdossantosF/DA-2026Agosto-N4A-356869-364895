package ort.da.batallaNaval.modelos;
import lombok.Getter;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class Celda {

    @Getter
    private int fila;
    @Getter
    private int columna;
    @Getter
    private Barco barco;
    @Getter
    private Disparo disparo;

    public Celda(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }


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

    public void setBarco(Barco barco) {
        this.barco = barco;
    }

    public int getTamanioBarco() {
      return this.barco.getTamanio();
    }

    public boolean isBarcoHundido() {
        return this.barco.isHundido();
    }

}