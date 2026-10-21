package ort.da.batallaNaval.presentador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ort.da.batallaNaval.modelos.Fachada;
import ort.da.batallaNaval.modelos.Batalla;
import ort.da.batallaNaval.modelos.Tactica;
import jakarta.servlet.http.HttpSession;
import ort.da.batallaNaval.dtos.BatallaDto;
import ort.da.batallaNaval.dtos.tacticaDto;
import ort.da.batallaNaval.dtos.tipoDeBarcoDto;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

//CU2
@RestController
@RequestMapping("/prepararBatalla")
public class PresentadorPrepararBatalla {
    private Fachada f;
    // private Batalla batalla = null;

    public PresentadorPrepararBatalla(Fachada fachada) {
        this.f = fachada;
    }

    @PostMapping("/vistaConectada")
    public Commands vistaConectada() {
        // TODO: process POST request

        return Commands.create(tacticas(), tipoDeBarcos());
    }

    // String lugar, int filas, int columnas, Tactica tactica
    @PostMapping("/prepararNuevaBatalla")
    public Commands prepararNuevaBatalla(@RequestParam String lugar, @RequestParam int filas,
            @RequestParam int columnas, @RequestParam String tactica,
            @RequestParam List<Integer> cantidades, HttpSession session) throws BatallaNavalException {
        batalla = f.crearBatalla(lugar, filas, columnas, tactica, cantidades);
        session.setAttribute("batalla", new BatallaDto(batalla));
        return Commands.create(irADesplegarFlota());

        //si no se crea la batalla y no se redirecciona a desplegar flota, a donde va?
    }
    // return new Command("accesoPermitido","crearContacto.html");

    private Command irADesplegarFlota() {
        return new Command("desplegarFlota", "desplegarFlota.html");

    }

    // COMMANDS
    private Command tacticas() {
        return new Command("tacticas", tacticaDto.listaTacticasDtos(f.getTacticas()));
    }

    private Command tipoDeBarcos() {
        return new Command("tiposDeBarcos", tipoDeBarcoDto.listaTiposDeBarcoDtos(f.getTiposDeBarco()));
    }

    /*
     * private Command clientes(ArrayList<Cliente> clientes, Producto pmb) {
     * 
     * List<ClienteDto> dtos = new ArrayList<>();
     * SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
     * 
     * for (Cliente c : clientes) {
     * 
     * ClienteDto dto = new ClienteDto(c);
     * Date ultimaCompra = f.ultimaCompra(c, pmb).getFecha();
     * dto.setUltimaCompra(sdf.format(ultimaCompra));
     * dtos.add(dto);
     * }
     * return new Command("clientes", dtos);
     * 
     * }
     * 
     * private Command producto(Producto p) {
     * 
     * return new Command("producto", new ProductoDto(p));
     * }
     * 
     * private Command mensaje(String mensaje) {
     * // TODO Auto-generated method stub
     * return new Command("mensaje", mensaje);
     * }
     */
}
