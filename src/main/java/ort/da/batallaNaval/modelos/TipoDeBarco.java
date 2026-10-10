package ort.da.batallaNaval.modelos;

public class TipoDeBarco {

    private String nombre;
    private int tamanio;

    public TipoDeBarco(String nombre, int tamanio) {
        this.nombre = nombre;
        this.tamanio = tamanio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamanio() {
        return tamanio;
    }
    
}