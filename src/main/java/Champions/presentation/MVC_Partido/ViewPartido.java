package Champions.presentation.MVC_Partido;

import Champions.presentation.MVC_Tabla.ControllerTabla;
import lombok.Data;

import javax.swing.*;
@Data
public class ViewPartido {
    private JPanel panelPrincipal;
    private JTable tableEquipos;
    private JScrollPane scrollEquipos;
    private JButton botonGenerarCalendariodePartidos;
    private JButton eliminarCalendarioButton;
    private JButton avanzarFaseButton;
    private JButton registrarResultadoButton;


    /// MVC
    private ControllerPartido controllerPartido;
    private ModelPartido modelPartido;
    private ControllerTabla controllerTabla;

    public void setControllerTabla(ControllerTabla ct) {
        this.controllerTabla = ct;
    }

    public ViewPartido(ModelPartido model) {
        this.modelPartido = model;

        tableEquipos.setModel(model.getTableModel());
        scrollEquipos.setViewportView(tableEquipos);

        initController();
    }

    private void initController() {

        eliminarCalendarioButton
                .addActionListener(e -> controllerPartido.borrarCalendario());

        botonGenerarCalendariodePartidos
                .addActionListener(e->controllerPartido.generarCalendario());

        avanzarFaseButton
                .addActionListener(e -> controllerPartido.siguienteJornada());

        registrarResultadoButton.addActionListener(
                e -> controllerPartido.registrarResultado()
        );
    }
}
