package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;

public class Ronda {
    private int numero;
    private List<Disparo> disparos = new ArrayList<>();

    public Ronda(int numero) {
        this.numero = numero;
    }

    public void agregarDisparo(Disparo disparo) {
        disparos.add(disparo);
    }

    public int getNumero() {
        return numero;
    }

    public List<Disparo> getDisparos() {
        return disparos;
    }
}
