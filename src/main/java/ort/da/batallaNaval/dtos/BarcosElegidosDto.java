package ort.da.batallaNaval.dtos;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import ort.da.batallaNaval.modelos.Barco;

public class BarcosElegidosDto {
    @Getter
    private String nombre;

    public BarcosElegidosDto(Barco barco) {
        this.nombre = barco.getTipo().getNombre();
    }

    public static List<BarcosElegidosDto> listaBarcosDtos(List<Barco> barcos) {
        List<BarcosElegidosDto> dtos = new ArrayList<>();
        for (Barco b : barcos) {
            dtos.add(new BarcosElegidosDto(b));
        }
        return dtos;
    }


}
