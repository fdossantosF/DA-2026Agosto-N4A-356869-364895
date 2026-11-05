package ort.da.batallaNaval.dtos;
import java.util.ArrayList;
import java.util.List;
import ort.da.batallaNaval.modelos.Tactica;
import ort.da.batallaNaval.modelos.TipoTactica;

public class tacticaDto {
    private String nombre;

    public tacticaDto(String nombre) {
        this.nombre = nombre;
    }

    public static List<tacticaDto> listaTacticasDtos(List<TipoTactica> lista) {
        List<tacticaDto> dtos = new ArrayList<>();
        for (TipoTactica t : lista) {
            dtos.add(new tacticaDto(t.getNombre()));
        }
        return dtos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
