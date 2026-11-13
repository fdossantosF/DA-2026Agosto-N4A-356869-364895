package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;

public class ModoAtaque implements ModoCazaYAtaque {
    @Override
    public Celda elegirCelda(Oceano oceanoEnemigo) {
        for (Celda impacto : impactosSinHundir(oceanoEnemigo)) {
            for (Celda vecina : vecinas(oceanoEnemigo, impacto)) {
                if (vecina != null && !vecina.fueDisparada()) {
                    return vecina;
                }
            }
        }
        return new ModoCaza().elegirCelda(oceanoEnemigo);
    }

    private List<Celda> impactosSinHundir(Oceano oceano) {
        List<Celda> impactos = new ArrayList<>();
        for (int f = 0; f < oceano.getFilas(); f++) {
            for (int c = 0; c < oceano.getColumnas(); c++) {
                Celda celda = oceano.getCeldaSiExiste(f, c);
                if (celda.fueDisparada() && celda.tieneBarco() && !celda.isBarcoHundido()) {
                    impactos.add(celda);
                }
            }
        }
        return impactos;
    }

    private Celda[] vecinas(Oceano oceano, Celda celda) {
        int f = celda.getFila();
        int c = celda.getColumna();
        return new Celda[] {
                oceano.getCeldaSiExiste(f - 1, c),
                oceano.getCeldaSiExiste(f + 1, c),
                oceano.getCeldaSiExiste(f, c - 1),
                oceano.getCeldaSiExiste(f, c + 1)
        };
    }
}
