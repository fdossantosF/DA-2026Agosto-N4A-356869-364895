package ort.da.batallaNaval.dtos;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import ort.da.batallaNaval.modelos.TipoDeBarco;

public class tipoDeBarcoDto {
    @Getter 
    private String nombre;
    @Getter
    private int tamanio;

    public tipoDeBarcoDto(String nombre, int tamanio) {
        this.nombre = nombre;
        this.tamanio = tamanio;
    }
    
    public static List<tipoDeBarcoDto> listaTiposDeBarcoDtos(List<TipoDeBarco> lista) {
        List<tipoDeBarcoDto> dtos = new ArrayList<>();
        for (TipoDeBarco t : lista) {
            dtos.add(new tipoDeBarcoDto(t.getNombre(), t.getTamanio()));
        }
        return dtos;
    }
}
