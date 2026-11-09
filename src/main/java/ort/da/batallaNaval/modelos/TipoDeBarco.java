package ort.da.batallaNaval.modelos;

import lombok.Getter;

public class TipoDeBarco {

    @Getter
    private String nombre;
    @Getter
    private int tamanio;

    public TipoDeBarco(String nombre, int tamanio) {
        this.nombre = nombre;
        this.tamanio = tamanio;
    }

    
}