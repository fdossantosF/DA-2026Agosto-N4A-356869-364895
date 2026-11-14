package ort.da.batallaNaval.dtos;

import lombok.Getter;
import ort.da.batallaNaval.modelos.Batalla;

public class BatallaDto {
    @Getter
    private String lugar;
    @Getter
    private String estado;

    public BatallaDto(Batalla batalla) {
        this.lugar = batalla.getLugar();
        this.estado = batalla.getEstado();
    }


}
