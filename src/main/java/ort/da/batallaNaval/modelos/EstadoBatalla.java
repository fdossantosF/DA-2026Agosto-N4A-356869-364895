package ort.da.batallaNaval.modelos;

import lombok.Getter;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public abstract class EstadoBatalla {
    @Getter
    private Batalla batalla;
    @Getter
    private String nombre;

    public EstadoBatalla(String nombre) {
        this.nombre = nombre;
    }

    public EstadoBatalla(Batalla batalla) {
        this.batalla = batalla;
    }

    public abstract void iniciarCombate() throws BatallaNavalException;

    public abstract void jugarRonda(int fila, int columna) throws BatallaNavalException;

    
    public boolean esGanada() {
        return false;
    }

    public boolean esPerdida() {
        return false;
    }

    public boolean estaEnPreparacion() {
       return false;
    }
}
