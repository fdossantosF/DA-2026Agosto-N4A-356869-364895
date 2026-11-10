package ort.da.batallaNaval.presentador;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

import ort.da.batallaNaval.dtos.BarcosElegidosDto;
import ort.da.batallaNaval.dtos.BatallaDto;
import ort.da.batallaNaval.excepciones.BatallaNavalException;
import ort.da.batallaNaval.modelos.Batalla;
import ort.da.batallaNaval.modelos.Fachada;

@RestController
@RequestMapping("/librarBatalla")
@Scope("session")
public class PresentadorLibrarBatalla {
    private Fachada f;
    private Batalla batalla;

    public PresentadorLibrarBatalla(Fachada fachada) {
        this.f = fachada;
    }

    @PostMapping("/vistaConectada")
    public Commands vistaConectada(@SessionAttribute(name = "batalla", required = false) BatallaDto batallaDto)
            throws BatallaNavalException {
        if (batallaDto != null) {
            batalla = f.buscarBatalla(batallaDto.getLugar());

        }
        return Commands.create(lugarCombate(), oceanoHumano(), oceanoMaquina(), estadoBatalla());
    }

    // COMMANDS
    private Command lugarCombate() {
        return new Command("lugarBatalla", batalla.getLugar());
    }


    private Command numeroRonda() {
        return new Command("numeroRonda", batalla.getNumeroRonda()); 
    }


    private Command oceanoHumano() {
        return new Command("oceanoMaquina", batalla.getOceanoHumano());
    }

    private Command oceanoMaquina() {
        return new Command("oceanoMaquina", batalla.getOceanoMaquina());
    }

    private Command estadoBatalla(){
        return new Command("estadoBatalla", batalla.getEstado());
    }
}