package ort.da.batallaNaval.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/desplegarFlota")
public class PresentadorDesplegarFlota {

     @PostMapping("/vistaConectada")
    public Commands vistaConectada() {
        return Commands.create();
    }

    

}
