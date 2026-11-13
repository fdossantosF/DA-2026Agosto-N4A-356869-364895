package ort.da.batallaNaval.modelos;

import lombok.Getter;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public abstract class Tactica {
    @Getter
    private String nombre;

    public Tactica(String nombre) {
        this.nombre = nombre;
    }

    public abstract Celda elegirCelda(Oceano oceanoEnemigo);

    public void informarDisparo(Disparo disparo) {
    }
}
