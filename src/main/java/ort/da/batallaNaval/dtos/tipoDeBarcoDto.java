package ort.da.batallaNaval.dtos;

import java.util.ArrayList;
import java.util.List;
import ort.da.batallaNaval.modelos.TipoDeBarco;

public class tipoDeBarcoDto {
    private String nombre;
    private int tamanio;

    public tipoDeBarcoDto(String nombre, int tamanio) {
        this.nombre = nombre;
        this.tamanio = tamanio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void setTamanio(int tamanio) {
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
