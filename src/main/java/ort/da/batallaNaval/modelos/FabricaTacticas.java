package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class FabricaTacticas {

    public static Tactica crearTactica(TipoTactica tipo) {
        switch (tipo.getNombre()){
            case "Secuencial":
                return new TacticaSecuencial();
            case "Espiral":
                return new TacticaEspiral();
            case "Caza y ataque":
                return new TacticaCazaYAtaque();
            default:
                return new TacticaSecuencial();
        }
    }
}
