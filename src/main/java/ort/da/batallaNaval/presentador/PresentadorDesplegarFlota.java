package ort.da.batallaNaval.presentador;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

import ort.da.batallaNaval.dtos.BarcosElegidosDto;
import ort.da.batallaNaval.dtos.BatallaDto;
import ort.da.batallaNaval.dtos.tipoDeBarcoDto;
import ort.da.batallaNaval.excepciones.BatallaNavalException;
import ort.da.batallaNaval.modelos.Barco;
import ort.da.batallaNaval.modelos.Batalla;
import ort.da.batallaNaval.modelos.Fachada;
import ort.da.batallaNaval.modelos.TipoOrientacion;

@RestController
@RequestMapping("/desplegarFlota")
@Scope("session")
public class PresentadorDesplegarFlota {
    private Fachada f;
    private Batalla batalla;
    private List<Barco> barcos;
    private List<TipoOrientacion> orientaciones;


    public PresentadorDesplegarFlota(Fachada fachada) {
        this.f = fachada;
    }

    @PostMapping("/vistaConectada")
    public Commands vistaConectada(@SessionAttribute(name = "batalla", required = false) BatallaDto batallaDto)
            throws BatallaNavalException {
        if (batallaDto != null) {
            batalla = f.buscarBatalla(batallaDto.getLugar());

        }
        return Commands.create(lugarCombate(), flotaHumano(), oceanoHumano(), oceanoMaquina(), orientaciones());
    }

    @PostMapping("/posicionar")
    public Commands posicionar(@RequestParam int posBarco, @RequestParam int fila,
            @RequestParam int columna, @RequestParam int posOrientacion) throws BatallaNavalException {
        Barco barco = barcos.get(posBarco);
        TipoOrientacion to = orientaciones.get(posOrientacion);
        batalla.posicionarBarco(barco, fila, columna, to);
        return Commands.create(oceanoHumano());
    }

    @PostMapping("/seleccionarOrientacion")
    public Commands seleccionarOrientacion(@RequestParam int posOrientacion) {
        orientacion = f.getOrientaciones().get(posOrientacion);
        return Commands.create(leyenda());
    }

    @PostMapping("/aguasEnemigas")
    public Commands aguasEnemigas() throws BatallaNavalException {
        throw new BatallaNavalException("No puede ubicar barcos en aguas enemigas");
    }

    @PostMapping("/librarBatalla")
    public Commands librarBatalla() throws BatallaNavalException {
        batalla.iniciarCombate();
        return Commands.create(irALibrarBatalla());
    }

    private Command lugarCombate() {
        return new Command("tituloBusqueda", "Lugar de combate " + batalla.getLugar());
    }

    private Command flotaHumano() {
        barcos = batalla.getFlotaHumanoOrdenada();
        return new Command("flotaHumano", BarcosElegidosDto.listaBarcosDtos(barcos));
    }

    private Command oceanoHumano() {
        return new Command("oceanoMaquina", batalla.getOceanoHumano());
    }

    private Command oceanoMaquina() {
        return new Command("oceanoMaquina", batalla.getOceanoMaquina());
    }

    private Command orientaciones() {
        orientaciones = f.getOrientaciones();
        return new Command("orientaciones", orientaciones);
    }

    private Command irALibrarBatalla() {
        return new Command("librarBatalla", "librarBatalla.html");

    }

    private Command leyenda() {
        List<Barco> disponibles = batalla.getFlotaHumanoOrdenada();
        if (disponibles.isEmpty()) {
            return new Command("leyenda", "Batalla preparada");
        }
        return new Command("leyenda", "Posicione su " + batalla.getTipoBarco() + " en forma " + orientacion.getTipo().toLowerCase());
    }

    
}
