package ort.da.batallaNaval.modelos;

/**
 * Tactica
 */
public abstract class Tactica {
    private String nombre;

    public Tactica(String nombre) {
        this.nombre = nombre;
    }

    /** Devuelve la próxima celda a la que hay que disparar en el océano enemigo. */
    public abstract Celda elegirCelda(Oceano oceanoEnemigo);

    public String getNombre() {
        return nombre;
    }
}
