package ort.da.batallaNaval.presentador;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import ort.da.batallaNaval.dtos.BatallaDto;
import ort.da.batallaNaval.dtos.BatallaSalaDto;
import ort.da.batallaNaval.excepciones.BatallaNavalException;
import ort.da.batallaNaval.modelos.Batalla;
import ort.da.batallaNaval.modelos.Fachada;

@RestController
@RequestMapping("/salaOperaciones")
@Scope("session")

public class PresentadorSalaOperaciones {

    private Fachada f;


    public PresentadorSalaOperaciones(Fachada fachada) {
        this.f = fachada;
    }

    @PostMapping("/vistaConectada")
    public Commands vistaConectada() {

        return Commands.create(batallasGanadas(), batallasPerdidas(), porcentajeExito(), listaBatallas());
    }

    @PostMapping("/nuevaBatalla")
    public Commands nuevaBatalla() {
        return Commands.create(irAPrepararBatalla());
    }

    @PostMapping("/entrar")
    public Commands entrar(@RequestParam String lugar, HttpSession session) throws BatallaNavalException {
        Batalla batalla = f.buscarBatalla(lugar);
        session.setAttribute("batalla", new BatallaDto(batalla));
        if (batalla.estaEnPreparacion()) {
            return Commands.create(irADesplegarFlota());
        }
        return Commands.create(new Command("irA", "librarBatalla.html"));
    }

    // COMMANDS
    private Command batallasGanadas() {
        return new Command("batallasGanadas", f.getTotalGanadas());
    }

    private Command batallasPerdidas() {
        return new Command("batallasPerdidas", f.getTotalPerdidas());
    }

    private Command porcentajeExito() {
        return new Command("porcentajeExito", f.getPorcentajeExito());
    }

    private Command listaBatallas() {
        return new Command("listadoBatallas", BatallaSalaDto.lista(f.getBatallas()));
    }

    private Command irAPrepararBatalla() {
        return new Command("prepararBatalla", "prepararBatalla.html");

    }

    private Command irAEntrarJugada() {
        return new Command("entrarJugada", "librarBatalla.html");// COMPLETAR CUANDO ESTE LA VISTA
    }

    private Command irADesplegarFlota() {
        return new Command("desplegarFlota", "desplegarFlota.html");

    }

    
}
