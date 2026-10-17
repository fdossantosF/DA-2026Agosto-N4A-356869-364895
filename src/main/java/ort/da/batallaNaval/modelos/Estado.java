package ort.da.batallaNaval.modelos;

/**
 * Estado de una batalla. Hay una única instancia de cada estado posible, así que
 * dos estados se pueden comparar con ==.
 */
public class Estado {

    private static final Estado EN_PREPARACION = new Estado("En preparación");
    private static final Estado EN_COMBATE = new Estado("En combate");
    private static final Estado GANADA = new Estado("Ganada");
    private static final Estado PERDIDA = new Estado("Perdida");

    private String nombre;

    public Estado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public static Estado getEnPreparacion() {
        return EN_PREPARACION;
    }

    public static Estado getEnCombate() {
        return EN_COMBATE;
    }

    public static Estado getGanada() {
        return GANADA;
    }

    public static Estado getPerdida() {
        return PERDIDA;
    }
}
