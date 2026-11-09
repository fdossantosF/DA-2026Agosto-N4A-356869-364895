package ort.da.batallaNaval.dtos;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import ort.da.batallaNaval.modelos.Batalla;

public class BatallaSalaDto {
    @Getter
    private String lugar;
    @Getter
    private String dimensiones;
    @Getter
    private String estado;
    @Getter
    private String integridadPropia;
    @Getter
    private String integridadEnemiga;

    public BatallaSalaDto(Batalla b){
        this.lugar = b.getLugar();
        this.dimensiones = b.getAncho() + " x " + b.getAlto();
        this.estado = b.getEstado().getNombre();
        this.integridadPropia = b.getPartesSanasPropias() + "/" + b.getTamanioFlotaPropia();
        this.integridadEnemiga = b.getPartesSanasEnemigas() + "/" + b.getTamanioFlotaEnemiga();

    }

    public static List<BatallaSalaDto> lista(List<Batalla> batallas) {
        List<BatallaSalaDto> dtos = new ArrayList<>();
        for(Batalla b:batallas){
            dtos.add(new BatallaSalaDto(b));
        }
        return dtos;
    }
}
