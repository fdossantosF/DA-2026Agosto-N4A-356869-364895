package ort.da.batallaNaval.modelos;

import lombok.Getter;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

/**
 * Estado de una batalla. Hay una única instancia de cada estado posible, así
 * que
 * dos estados se pueden comparar con ==.
 */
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
}
