package ort.da.batallaNaval.dtos;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;
import ort.da.batallaNaval.modelos.Celda;

@Data
public class ValorDto {
    private int coordenadaVertical;
    private int coordenadaHorizontal;
    private String valor;

    public ValorDto(int coordenadaVertical, int coordenadaHorizontal, String valor) {
        this.coordenadaHorizontal = coordenadaHorizontal;
        this.coordenadaVertical = coordenadaVertical;
        this.valor = valor;
    }

    public static List<ValorDto> barcos(List<Celda> celdas) {
        List<ValorDto> dtos = new ArrayList<>();
        for (Celda c : celdas) {
            dtos.add(new ValorDto(c.getFila(), c.getColumna(), "barco"));
        }
        return dtos;
    }

    public static List<ValorDto> disparos(List<Celda> celdas) {
        List<ValorDto> dtos = new ArrayList<>();
        for (Celda c : celdas) {
            String valor = "agua";
            if (c.tieneBarco()) {
                valor = "impacto";
            }
            dtos.add(new ValorDto(c.getFila(), c.getColumna(), valor));
        }
        return dtos;
    }
}
