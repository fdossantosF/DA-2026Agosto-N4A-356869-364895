package ort.da.batallaNaval.modelos;
import lombok.Getter;

public class TipoEstado {
    public static final TipoEstado EN_PREPARACION = new TipoEstado("En preparación");
    public static final TipoEstado EN_COMBATE = new TipoEstado("En combate");
    public static final TipoEstado GANADA = new TipoEstado("Ganada");
    public static final TipoEstado PERDIDA = new TipoEstado("Perdida");

    @Getter
    private String nombre;

    public TipoEstado(String nombre) {
        this.nombre = nombre;
    }
}
