package ort.da.batallaNaval.dtos;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import ort.da.batallaNaval.modelos.Batalla;

public class BatallaSalaDto {
    @Getter
    private String lugar;
    @Getter
    private int ancho;
    @Getter
    private int alto;
    @Getter
    private String estado;
    @Getter
    private int partesSanasPropias;
    @Getter
    private int tamanioFlotaPropia;
    @Getter
    private int partesSanasEnemigas;
    @Getter
    private int tamanioFlotaEnemiga;

    public BatallaSalaDto(Batalla b) {
        this.lugar = b.getLugar();
        this.ancho = b.getAncho();
        this.alto = b.getAlto();
        this.estado = b.getEstado();
        this.partesSanasPropias = b.getPartesSanasPropias();
        this.tamanioFlotaPropia = b.getTamanioFlotaPropia();
        this.partesSanasEnemigas = b.getPartesSanasEnemigas();
        this.tamanioFlotaEnemiga = b.getTamanioFlotaEnemiga();
    }

    public static List<BatallaSalaDto> lista(List<Batalla> batallas) {
        List<BatallaSalaDto> dtos = new ArrayList<>();
        for (Batalla b : batallas) {
            dtos.add(new BatallaSalaDto(b));
        }
        return dtos;
    }
}
