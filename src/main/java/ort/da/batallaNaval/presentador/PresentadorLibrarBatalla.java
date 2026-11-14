package ort.da.batallaNaval.presentador;

import org.springframework.context.annotation.Scope;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import ort.da.batallaNaval.dtos.BatallaDto;
import ort.da.batallaNaval.dtos.InicializarDto;
import ort.da.batallaNaval.dtos.ValorDto;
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

        } else {
            throw new BatallaNavalException("No hay una batalla seleccionada, vuelva a la sala de operaciones");
        }
        batalla.agregarObservador(this);
        return Commands.create(inicializar(), lugarCombate(), numeroRonda(), estadoBatalla(), bajas(),
                barcosPropios(), disparosRecibidos(), disparosRealizados(), barcosEnemigosRevelados());
    }

    @PostMapping("/disparar")
    public Commands disparar(@RequestParam int coordenadaVertical, @RequestParam int coordenadaHorizontal)
            throws BatallaNavalException {
        batalla.jugarRonda(coordenadaVertical, coordenadaHorizontal);
        return Commands.create(numeroRonda(), bajas(), disparosRecibidos(), disparosRealizados());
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

    private Command inicializar() {
        return new Command("inicializar", new InicializarDto(batalla.getAlto(), batalla.getAncho(),
                "/librarBatalla/aguasPropias", "/librarBatalla/disparar"));
    }

    private Command irASalaOperaciones() {
        return new Command("salaOperaciones", "index.html");
    }

    private Command lugarCombate() {
        return new Command("lugarBatalla", batalla.getLugar());
    }

    private Command numeroRonda() {
        return new Command("numeroRonda", batalla.getNumeroRonda());
    }

    private Command estadoBatalla() {
        return new Command("estadoBatalla", batalla.getEstado());
    }

    private Command barcosPropios() {
        return new Command("barcosPropios", ValorDto.barcos(batalla.getCeldasConBarcoHumano()));
    }

    private Command disparosRecibidos() {
        return new Command("disparosRecibidos", ValorDto.disparos(batalla.getCeldasDisparadasPropias()));
    }

    private Command disparosRealizados() {
        return new Command("disparosRealizados", ValorDto.disparos(batalla.getCeldasDisparadasEnemigas()));
    }

    private Command barcosEnemigosRevelados() {
        return new Command("barcosEnemigosRevelados", ValorDto.barcos(batalla.getBarcosEnemigosRevelados()));
    }

    private Command bajas() {
        return new Command("listaBajas", batalla.getBajasEnemigas());
    }

    @Override
    public void actualizar(Observable origen, Object evento) {
        if (evento.equals(Batalla.Eventos.RONDA_JUGADA)) {
            conexionNavegador.enviarJSON(Commands.create(numeroRonda(), bajas(),
                    disparosRecibidos(), disparosRealizados()));
        }
        if (evento.equals(Batalla.Eventos.CAMBIO_ESTADO)) {
            conexionNavegador.enviarJSON(Commands.create(estadoBatalla(), barcosEnemigosRevelados()));
        }
    }

}