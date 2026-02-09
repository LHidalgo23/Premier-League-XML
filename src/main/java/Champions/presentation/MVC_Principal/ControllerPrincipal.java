package Champions.presentation.MVC_Principal;

import Champions.presentation.MVC_Equipo.*;
import Champions.presentation.MVC_Partido.ControllerPartido;
import Champions.presentation.MVC_Partido.ModelPartido;
import Champions.presentation.MVC_Partido.ViewPartido;
import Champions.presentation.MVC_Tabla.*;

import javax.swing.*;

public class ControllerPrincipal {

    private VistaPrincipal view;

    public ControllerPrincipal(VistaPrincipal view) {
        this.view = view;
        view.setControllerPrincipal(this);
    }

    public void abrirEquipos() {

        ViewEquipo viewEquipo = new ViewEquipo();
        ModelEquipo modelEquipo = new ModelEquipo();
        ControllerEquipo controllerEquipo = new ControllerEquipo(viewEquipo, modelEquipo);

        JFrame frame = new JFrame("Gestion de Equipos");
        frame.setContentPane(viewEquipo.getPanelPrincipal());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setUndecorated(false);
        frame.setResizable(true);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void abrirTablaPosiciones() {

        ViewTabla viewTabla = new ViewTabla();
        ModelTabla modelEquipo = new ModelTabla();
        ControllerTabla controllerTabla = new ControllerTabla(viewTabla, modelEquipo);
        controllerTabla.refrescarTabla();

        JFrame frame = new JFrame("Tabla de Posiciones");
        frame.setContentPane(viewTabla.getPanelPrincipal());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setUndecorated(false);
        frame.setResizable(true);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void abrirTablaPorJornada(){
        ModelTabla modelTabla = new ModelTabla();
        ViewTabla viewTabla = new ViewTabla();
        ControllerTabla controllerTabla =
                new ControllerTabla(viewTabla, modelTabla);

        ModelPartido modelPartido = new ModelPartido();
        ViewPartido viewPartido = new ViewPartido(modelPartido);

        ControllerPartido controllerPartido =
                new ControllerPartido(viewPartido, modelPartido, controllerTabla);
        controllerPartido.listarPartidosPorJornada();


        viewPartido.setControllerPartido(controllerPartido);
        viewPartido.setControllerTabla(controllerTabla);

        viewPartido.getAvanzarFaseButton().setEnabled(false);
        viewPartido.getBotonGenerarCalendariodePartidos().setEnabled(false);
        viewPartido.getEliminarCalendarioButton().setEnabled(false);
        viewPartido.getRegistrarResultadoButton().setEnabled(false);

        JFrame frame = new JFrame("Tabla por Jornada");
        frame.setContentPane(viewPartido.getPanelPrincipal());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setUndecorated(false);
        frame.setResizable(true);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void abrirListarEquipos() {

        ViewEquipo view = new ViewEquipo();
        ModelEquipo model = new ModelEquipo();
        ControllerEquipo controllerEquipo =
                new ControllerEquipo(view, model);

        controllerEquipo.mostrarEquiposDialogo();
    }

    public void registrarResultado(){
        ModelTabla modelTabla = new ModelTabla();
        ViewTabla viewTabla = new ViewTabla();
        ControllerTabla controllerTabla =
                new ControllerTabla(viewTabla, modelTabla);

        ModelPartido modelPartido = new ModelPartido();
        ViewPartido viewPartido = new ViewPartido(modelPartido);

        ControllerPartido controllerPartido =
                new ControllerPartido(viewPartido, modelPartido, controllerTabla);


        viewPartido.setControllerPartido(controllerPartido);
        viewPartido.setControllerTabla(controllerTabla);

        viewPartido.getAvanzarFaseButton().setEnabled(false);
        viewPartido.getBotonGenerarCalendariodePartidos().setEnabled(false);
        viewPartido.getEliminarCalendarioButton().setEnabled(false);

        JFrame frame = new JFrame("Registrar Resultado");
        frame.setContentPane(viewPartido.getPanelPrincipal());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setUndecorated(false);
        frame.setResizable(true);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }

    public void abrirListarPartido(){

        ModelTabla modelTabla = new ModelTabla();
        ViewTabla viewTabla = new ViewTabla();
        ControllerTabla controllerTabla =
                new ControllerTabla(viewTabla, modelTabla);

        ModelPartido modelPartido = new ModelPartido();
        ViewPartido viewPartido = new ViewPartido(modelPartido);

        ControllerPartido controllerPartido =
                new ControllerPartido(viewPartido, modelPartido, controllerTabla);


        viewPartido.setControllerPartido(controllerPartido);
        viewPartido.setControllerTabla(controllerTabla);

        JFrame frame = new JFrame("Partidos");
        frame.setContentPane(viewPartido.getPanelPrincipal());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setUndecorated(false);
        frame.setResizable(true);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }


    public void salirAplicacion() {
        System.exit(0);
    }

}
