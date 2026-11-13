package ort.da.batallaNaval.modelos;

import lombok.Getter;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class Disparo {
    @Getter
    private Celda celda;
    @Getter
    private boolean hundioBarco;

    public Disparo(Celda celda) throws BatallaNavalException {
        this.celda = celda;
        celda.recibirDisparo(this);
        this.hundioBarco = celda.tieneBarco() && celda.isBarcoHundido();
    }

    public int getTamanioBarco() {
        return celda.getTamanioBarco();
    }

    public boolean hundioBarco() {
        return hundioBarco;
    }

    public boolean fueImpacto() {
        return celda.tieneBarco();
    }
}