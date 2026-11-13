package ort.da.batallaNaval.presentador;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import ort.da.batallaNaval.dtos.BarcosElegidosDto;
import ort.da.batallaNaval.dtos.BatallaDto;
import ort.da.batallaNaval.excepciones.BatallaNavalException;
import ort.da.batallaNaval.modelos.Batalla;
import ort.da.batallaNaval.modelos.Fachada;
import ort.da.batallaNaval.observador.Observable;
import ort.da.batallaNaval.observador.Observador;

@RestController
@RequestMapping("/librarBatalla")
@Scope("session")
public class PresentadorLibrarBatalla implements Observador {
    private Fachada f;
    private Batalla batalla;
    private ConexionNavegador conexionNavegador;

    public PresentadorLibrarBatalla(Fachada fachada, ConexionNavegador conexion) {
        this.f = fachada;
        this.conexionNavegador = conexion;
    }

    @GetMapping(value = "/registrarSSE", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter registrarSSE() {
        conexionNavegador.conectarSSE();
        return conexionNavegador.getConexionSSE();
    }

    @PostMapping("/vistaConectada")
    public Commands vistaConectada(@SessionAttribute(name = "batalla", required = false) BatallaDto batallaDto)
            throws BatallaNavalException {
        if (batallaDto != null) {
            batalla = f.buscarBatalla(batallaDto.getLugar());

        }
        batalla.agregarObservador(this);
        return Commands.create(lugarCombate(), oceanoHumano(), oceanoMaquina(), estadoBatalla());
    }

    // NO ESTA COMPLETADO!!!!!!!!!!!!!!!!!!!!!!!!!!!
    @PostMapping("/disparar")
    public void disparar(@RequestParam int coordenadaVertical, @RequestParam int coordenadaHorizontal)
            throws BatallaNavalException {
        batalla.jugarRonda(coordenadaVertical, coordenadaHorizontal);
        // Commands c = Commands.create();
        // agregarDatosBatalla(c); // se repinta todo lo que cambia
        // return c;
    }

    @PostMapping("/vistaDesconectada")
    public void vistaDesconectada() {
        if (batalla != null) {
            batalla.quitarObservador(this);
        }
    }

    @PostMapping("/aguasPropias")
    public Commands aguasPropias() throws BatallaNavalException {
        throw new BatallaNavalException("No puede disparar a sus propias aguas");
    }

    @PostMapping("/volver")
    public Commands volver() {
        return Commands.create(irASalaOperaciones());
    }

    // COMMANDS
    private Command irASalaOperaciones() {
        return new Command("salaOperaciones", "index.html");
    }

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

    private Command estadoBatalla() {
        return new Command("estadoBatalla", batalla.getEstado());
    }

    private Command bajas() {
        return new Command("bajasEnemigas", batalla.getBajasEnemigas());
    }

    private Command mensaje(String mensaje) {
        return new Command("mensaje", mensaje);
    }

    @Override
    public void actualizar(Observable origen, Object evento) {
        if (evento.equals(Batalla.Eventos.RONDA_JUGADA)) {
            // devuelve commands con todos los datos de la partida
        }
        if (evento.equals(Batalla.Eventos.CAMBIO_ESTADO)) {
            conexionNavegador.enviarJSON(mensaje(batalla.getEstado()));
        }
    }

    /*
     * @Override
     * public void actualizar(Observable origen, Object evento) {
     * if (evento.equals(Batalla.Eventos.RONDA_JUGADA)) {
     * Commands c = Commands.create();
     * agregarDatosBatalla(c); // celdas, ronda y bajas
     * conexionNavegador.enviarJSON(c);
     * }
     * if (evento.equals(Batalla.Eventos.CAMBIO_ESTADO)) {
     * String nuevoEstado = ((Batalla) origen).getEstado();
     * conexionNavegador.enviarJSON(Commands.create(estadoBatalla(),
     * new Command("mensaje", "La batalla cambió a " + nuevoEstado)));
     * }
     * }
     */
}