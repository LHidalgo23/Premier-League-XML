package Champions.presentation.MVC_Principal;

import lombok.Data;

import javax.swing.*;

@Data

public class VistaPrincipal {
    private JPanel panelPrincipal;
    private JButton calendarioDePartidos;
    private JButton listarEquipos;
    private JButton registrarEquipo;
    private JButton listarCalendariosporJornada;
    private JButton registrarResultadodePartido;
    private JButton mostrarTabladePosiciones;
    private JButton salir;

    private ControllerPrincipal controllerPrincipal;
    private ModelPrincipal modelPrincipal;

    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal) {
        this.controllerPrincipal = controllerPrincipal;

        registrarEquipo.addActionListener(e ->
                controllerPrincipal.abrirEquipos()
        );

        mostrarTabladePosiciones.addActionListener(e ->
                controllerPrincipal.abrirTablaPosiciones()
        );

        listarEquipos.addActionListener(e ->
                controllerPrincipal.abrirListarEquipos()
        );

        salir.addActionListener(e ->
                controllerPrincipal.salirAplicacion()
        );

        calendarioDePartidos.addActionListener(e ->
                controllerPrincipal.abrirListarPartido()
        );

        registrarResultadodePartido.addActionListener(e ->
                controllerPrincipal.registrarResultado()
        );
        listarCalendariosporJornada.addActionListener(e ->
                controllerPrincipal.abrirTablaPorJornada()
        );
    }
}
