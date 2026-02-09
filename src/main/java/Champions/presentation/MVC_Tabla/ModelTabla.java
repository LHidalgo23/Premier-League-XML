package Champions.presentation.MVC_Tabla;

import Champions.modelo.Equipo;
import Champions.presentation.AbstractModel;
import lombok.Data;

import java.util.List;

@Data
public class ModelTabla extends AbstractModel {

    private List<Equipo> equipos;

    public static final String EQUIPOS = "equipos";


    public void setEquipos(List<Equipo> equipos) {
        this.equipos = equipos;
        firePropertyChange(EQUIPOS);
    }
}
