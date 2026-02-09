package Champions.presentation.MVC_Tabla;

import Champions.modelo.Equipo;
import Champions.service.EquipoService;

import java.util.Comparator;
import java.util.List;

public class ControllerTabla {

    private ViewTabla view;
    private ModelTabla model;
    private EquipoService service;

    public ControllerTabla(ViewTabla view, ModelTabla model) {

        this.view = view;
        this.model = model;
        this.service = EquipoService.getInstance();

        service.recargarDesdeXML();
        cargarTabla();

        view.setController(this);
        view.setModel(model);
    }

    public void cargarTabla() {

        List<Equipo> equipos = service.listar();

        equipos.sort(
                Comparator
                        .comparingInt(Equipo::getPuntos).reversed()
                        .thenComparingInt(Equipo::getDiferenciaGoles).reversed()
                        .thenComparingInt(Equipo::getGolesFavor).reversed()
                        .thenComparing(Equipo::getNombre)
        );

        model.setEquipos(equipos);
    }

    public void refrescarTabla() {
        cargarTabla();
    }

}

