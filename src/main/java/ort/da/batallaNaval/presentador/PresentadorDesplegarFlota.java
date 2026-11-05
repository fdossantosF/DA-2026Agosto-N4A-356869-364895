package ort.da.batallaNaval.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

import ort.da.batallaNaval.dtos.BatallaDto;
import ort.da.batallaNaval.excepciones.BatallaNavalException;
import ort.da.batallaNaval.modelos.Batalla;
import ort.da.batallaNaval.modelos.Fachada;

@RestController 
@RequestMapping("/desplegarFlota")
public class PresentadorDesplegarFlota {
    private Fachada f;

     public PresentadorDesplegarFlota(Fachada fachada) {
        this.f = fachada;
    }
     @PostMapping("/vistaConectada")
    public Commands vistaConectada(@SessionAttribute(name="batalla", required=false) BatallaDto batallaDto) throws BatallaNavalException {
        if(batallaDto!=null){
            Batalla batalla = f.buscarBatalla(batallaDto.getLugar());

        }
        return Commands.create();
    }

    

}
