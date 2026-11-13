package ort.da.batallaNaval.modelos;

import java.util.List;
import java.util.Random;

public class ModoCaza implements ModoCazaYAtaque {
    @Override
    public Celda elegirCelda(Oceano oceanoEnemigo) {
        List<Celda> libres = oceanoEnemigo.getCeldasNoDisparadas();
        if (libres.isEmpty()) {
            return null;
        }
        return libres.get(new Random().nextInt(libres.size()));
    }
}