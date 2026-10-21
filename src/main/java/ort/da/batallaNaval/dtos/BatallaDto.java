package ort.da.batallaNaval.dtos;

import ort.da.batallaNaval.modelos.Batalla;

public class BatallaDto {
    private String lugar;
    private String estado;
    //private int numeroDeRonda;

    public BatallaDto(Batalla batalla) {
        this.lugar = batalla.getLugar();
        this.estado = batalla.getEstado().getNombre();
        //this.numeroDeRonda = batalla.getNumeroDeRonda();
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // public int getNumeroDeRonda() {
    //     return numeroDeRonda;
    // }

    // public void setNumeroDeRonda(int numeroDeRonda) {
    //     this.numeroDeRonda = numeroDeRonda;
    // }
}
