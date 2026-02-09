package Champions.presentation.MVC_Partido;

import Champions.modelo.Equipo;
import Champions.modelo.Partido;
import Champions.presentation.MVC_Tabla.ControllerTabla;
import Champions.service.EquipoService;
import Champions.service.PartidoService;
import lombok.Data;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

@Data
public class ControllerPartido {

    private final ViewPartido view;
    private final ModelPartido model;
    private final PartidoService partidoService;


    private final EquipoService equipoService;

    private ControllerTabla controllerTabla;



    public ControllerPartido(ViewPartido view, ModelPartido model,ControllerTabla controllerTabla) {
        this.view = view;
        this.model = model;
        this.partidoService = new PartidoService();
        this.equipoService = new EquipoService();
        this.controllerTabla = controllerTabla;

        if (partidoService.existeCalendario()) {

            List<Partido> partidos =
                    partidoService.obtenerCalendarioGuardado();

            model.setPartidos(partidos);
            model.getTableModel().setPartidos(partidos);

            int jornada = partidoService.obtenerJornadaPendiente();

            if (jornada != -1) {
                model.setJornadaActual(jornada);
                mostrarJornadaActual();
            }

            view.getBotonGenerarCalendariodePartidos().setEnabled(false);
        }

    }

    ///  Nueva Fase solo lo que sirve


    private void cargarCalendarioSiExiste() {

        List<Partido> existentes =
                partidoService.obtenerCalendarioGuardado();

        if (!existentes.isEmpty()) {

            model.setPartidos(existentes);
            model.getTableModel().setPartidos(existentes);

            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "Temporada cargada desde archivo.",
                    "Calendario",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    public void borrarCalendario() {

        int opcion = JOptionPane.showConfirmDialog(
                view.getPanelPrincipal(),
                "¿Está seguro que desea eliminar la temporada actual?\n" +
                        "Se perderán todos los partidos y resultados.",
                "Eliminar Calendario",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        // Si el usuario dice NO → no hacemos nada
        if (opcion != JOptionPane.YES_OPTION) {
            return;
        }

        // Eliminamos desde el service
        partidoService.eliminarCalendario();
        model.setJornadaActual(1);

        // Limpiamos el modelo y la tabla
        model.getPartidos().clear();
        model.getTableModel().setPartidos(model.getPartidos());

        JOptionPane.showMessageDialog(
                view.getPanelPrincipal(),
                "La temporada fue eliminada correctamente.",
                "Calendario eliminado",
                JOptionPane.INFORMATION_MESSAGE
        );

        view.getBotonGenerarCalendariodePartidos().setEnabled(true);
        view.getEliminarCalendarioButton().setEnabled(false);
    }

    // luego lo reemplazás por TemporadaService / EquipoService real
    private List<Equipo> obtenerEquipos() {
        return equipoService.listar();
    }

    public void generarCalendario() {

        if (partidoService.existeCalendario()) {
            cargarCalendarioSiExiste();
            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "Ya existe una temporada.\nDebe eliminarla para crear otra.",
                    "Premier League",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        List<Equipo> equipos = obtenerEquipos();

        if (equipos.size() < 2) {
            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "Debe haber al menos 2 equipos",
                    "Premier League",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        List<Partido> partidos =
                partidoService.generarCalendarioPremier(equipos);

        model.setPartidos(partidos);
        model.getTableModel().setPartidos(partidos);



        model.setJornadaActual(1);
        iniciarJornadaActual();
        mostrarJornadaActual();

        partidoService.guardarCalendario(partidos);

        JOptionPane.showMessageDialog(
                view.getPanelPrincipal(),
                "Calendario Premier generado.\n" +
                        "Total de jornadas: " + (equipos.size() - 1),
                "Premier League",
                JOptionPane.INFORMATION_MESSAGE
        );

        view.getBotonGenerarCalendariodePartidos().setEnabled(false);
    }


    public void registrarResultado() {

        int fila = view.getTableEquipos().getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "Seleccione un partido de la tabla.",
                    "Resultado",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Partido p = model.getTableModel().getPartidoAt(fila);

        String glStr = JOptionPane.showInputDialog(
                view.getPanelPrincipal(),
                "Goles Local (" + p.getEquipoLocal().getNombre() + "):"
        );

        if (glStr == null) return;

        String gvStr = JOptionPane.showInputDialog(
                view.getPanelPrincipal(),
                "Goles Visitante (" + p.getEquipoVisitante().getNombre() + "):"
        );

        if (gvStr == null) return;

        try {

            int gl = Integer.parseInt(glStr);
            int gv = Integer.parseInt(gvStr);

            p.setGolesLocal(gl);
            p.setGolesVisitante(gv);

            partidoService.aplicarResultado(p);
            partidoService.guardarCalendario(model.getPartidos());
            controllerTabla.refrescarTabla();

            model.getTableModel().fireTableDataChanged();

            if (todosJugados()) {
                view.getAvanzarFaseButton().setEnabled(true);
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "Debe ingresar números válidos.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void mostrarJornadaActual() {

        int jornada = model.getJornadaActual();

        List<Partido> filtrados = model.getPartidos()
                .stream()
                .filter(p -> p.getJornada() == jornada)
                .toList();

        model.getTableModel().setPartidos(filtrados);
    }

    public void siguienteJornada() {


        if (!todosJugados()) {
            controllerTabla.refrescarTabla();

            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "Debe registrar el resultado de todos los partidos\n" +
                            "antes de pasar a la siguiente jornada.",
                    "Jornada incompleta",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int actual = model.getJornadaActual();

        int maxJornada = model.getPartidos()
                .stream()
                .mapToInt(Partido::getJornada)
                .max()
                .orElse(1);

        if (actual >= maxJornada) {

            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "La temporada ha finalizado.\n" +
                            "El campeón es: " + obtenerCampeon(),
                    "Fin de temporada",
                    JOptionPane.INFORMATION_MESSAGE
            );
            partidoService.guardarCalendario(model.getPartidos());
            return;
        }


        model.setJornadaActual(actual + 1);
        iniciarJornadaActual();
        mostrarJornadaActual();


        view.getAvanzarFaseButton().setEnabled(false);
    }

    private String obtenerCampeon() {

        return obtenerEquipos().stream()
                .sorted((a, b) -> {

                    if (b.getPuntos() != a.getPuntos())
                        return b.getPuntos() - a.getPuntos();

                    return b.getDiferenciaGoles()
                            - a.getDiferenciaGoles();
                })
                .findFirst()
                .map(Equipo::getNombre)
                .orElse("N/A");
    }

    private boolean todosJugados() {

        int jornada = model.getJornadaActual();

        return model.getPartidos().stream()
                .filter(p -> p.getJornada() == jornada)
                .allMatch(Partido::isResultado);
    }

    public void iniciarJornadaActual() {

        List<Partido> jornada = new ArrayList<>(
                model.getPartidos().stream()
                        .filter(p -> p.getJornada() == model.getJornadaActual())
                        .toList()
        );

        partidoService.simularJornada(jornada, 1);
        controllerTabla.refrescarTabla();

        partidoService.guardarCalendario(model.getPartidos());

        model.mostrarJornada(jornada);
    }

    public void listarPartidosPorJornada() {

        String input = JOptionPane.showInputDialog(
                view.getPanelPrincipal(),
                "Ingrese el número de jornada (1 - 31):"
        );

        if (input == null) return;

        int jornada;

        try {
            jornada = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "Debe ingresar un número válido (1 - 31).",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // Buscamos partidos de esa jornada
        List<Partido> partidosJornada = model.getPartidos().stream()
                .filter(p -> p.getJornada() == jornada)
                .toList();

        if (partidosJornada.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "La jornada " + jornada + " no existe. Mostrando la jornada que esta jugando.",
                    "Jornada",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // ¿Todos jugados?
        boolean completa = partidosJornada.stream()
                .allMatch(Partido::isResultado);

        if (!completa) {
            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "La jornada " + jornada + " aún no se ha jugado completamente. Mostrando la jornada que esta jugando.",
                    "Jornada incompleta",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        // Mostrar en la tabla
        model.getTableModel().setPartidos(partidosJornada);

        JOptionPane.showMessageDialog(
                view.getPanelPrincipal(),
                "Mostrando resultados de la jornada " + jornada,
                "Jornada",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


}