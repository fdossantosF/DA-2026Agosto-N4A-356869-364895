package ort.da.batallaNaval.dtos;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import ort.da.batallaNaval.modelos.Celda;

public class PosBarcoDto {
    @Getter
    private int coordenadaVertical; // la fila
    @Getter
    private int coordenadaHorizontal; // la columna
    @Getter
    private String valor; // "barco", "agua", "impacto" o "nada"

    public PosBarcoDto(int coordenadaVertical, int coordenadaHorizontal, String valor) {
        this.coordenadaVertical = coordenadaVertical;
        this.coordenadaHorizontal = coordenadaHorizontal;
        this.valor = valor;
    }

    public static List<PosBarcoDto> listaBarcos(List<Celda> celdas) {
        List<PosBarcoDto> dtos = new ArrayList<>();
        for (Celda c : celdas) {
            dtos.add(new PosBarcoDto(c.getFila(), c.getColumna(), "barco"));
        }
        return dtos;
    }

}
