package ort.da.batallaNaval.presentador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ort.da.batallaNaval.modelos.Fachada;
import ort.da.batallaNaval.modelos.TipoTactica;
import ort.da.batallaNaval.modelos.Batalla;
import jakarta.servlet.http.HttpSession;
import ort.da.batallaNaval.dtos.BatallaDto;
import ort.da.batallaNaval.dtos.tipoDeBarcoDto;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

@RestController
@RequestMapping("/prepararBatalla")
@Scope("session")
public class PresentadorPrepararBatalla {
    private Fachada f;
    private Batalla batalla;
    private List<TipoTactica> tacticas;

    public PresentadorPrepararBatalla(Fachada fachada) {
        this.f = fachada;
    }

    @PostMapping("/vistaConectada")
    public Commands vistaConectada() {
        return Commands.create(tacticas(), tipoDeBarcos());
    }

    // String lugar, int filas, int columnas, Tactica tactica
    @PostMapping("/prepararNuevaBatalla")
    public Commands prepararNuevaBatalla(@RequestParam String lugar, @RequestParam int filas,
            @RequestParam int columnas, @RequestParam int posTactica,
            @RequestParam List<Integer> cantidades, HttpSession session) throws BatallaNavalException {

        TipoTactica tt = tacticas.get(posTactica);
        batalla = f.crearBatalla(lugar, filas, columnas, tt, cantidades);
        session.setAttribute("batalla", new BatallaDto(batalla));
        return Commands.create(irADesplegarFlota());

        // si no se crea la batalla y no se redirecciona a desplegar flota, a donde va?
    }

    @PostMapping("/volver")
    public Commands volver() {
        return Commands.create(irASalaOperaciones());
    }

    // COMMANDS
    private Command irADesplegarFlota() {
        return new Command("desplegarFlota", "desplegarFlota.html");

    }

    private Command tacticas() {
        tacticas = f.getTipoTacticas();
        return new Command("tacticas", tacticas);
    }

    private Command tipoDeBarcos() {
        return new Command("tiposDeBarcos", tipoDeBarcoDto.listaTiposDeBarcoDtos(f.getTiposDeBarco()));
    }

    private Command irASalaOperaciones() {
        return new Command("salaOperaciones", "index.html");
    }

}
