package ort.da.batallaNaval.modelos;

import lombok.Getter;

public class TipoOrientacion {

    @Getter 
    private String tipo;

    public static final TipoOrientacion HORIZONTAL = new TipoOrientacion("HORIZONTAL");
    public static final TipoOrientacion VERTICAL = new TipoOrientacion("VERTICAL");

    public TipoOrientacion(String tipoO){
        tipo = tipoO;
    }

}
