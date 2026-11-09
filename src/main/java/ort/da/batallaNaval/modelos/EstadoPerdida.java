package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class EstadoPerdida extends EstadoBatalla {

    public EstadoPerdida(Batalla batalla) {
        super(batalla);
        // TODO Auto-generated constructor stub
    }

    @Override
    public void iniciarCombate() throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya comenzó.");
    }

    @Override
    public void jugarRonda(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException("La batalla todavía no comenzó.");

    }

    @Override 
    public boolean esPerdida(){
        return true;
    }
}
