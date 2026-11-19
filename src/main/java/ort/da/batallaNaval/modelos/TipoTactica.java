package ort.da.batallaNaval.modelos;

import lombok.Getter;

public class TipoTactica {
   @Getter
    private String nombre;

    public TipoTactica(String nombre) {
        this.nombre = nombre;
    }
}   

