package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class EstadoEnCombate extends EstadoBatalla {

    public EstadoEnCombate(Batalla batalla) {
        super(batalla, "En combate");

    }

    @Override
    public void iniciarCombate() throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya comenzó.");
    }

    @Override
    public void jugarRonda(int fila, int columna) throws BatallaNavalException {
        getBatalla().hacerJugarRonda(fila, columna);
        if (getBatalla().enemigoDerrotado()) {
            getBatalla().cambiarEstado(new EstadoGanada(getBatalla()));
        } else if (getBatalla().humanoDerrotado()) {
            getBatalla().cambiarEstado(new EstadoPerdida(getBatalla()));
        }
    }

}
