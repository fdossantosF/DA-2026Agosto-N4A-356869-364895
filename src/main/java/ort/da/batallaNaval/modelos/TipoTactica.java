package ort.da.batallaNaval.modelos;

import lombok.Getter;

/**
 * TipoTactica
 */
public class TipoTactica {
   @Getter
    private String nombre;

    public TipoTactica(String nombre) {
        this.nombre = nombre;
    }
}   

