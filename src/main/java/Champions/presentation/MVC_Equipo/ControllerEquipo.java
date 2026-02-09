package Champions.presentation.MVC_Equipo;

import Champions.modelo.Equipo;
import Champions.service.EquipoService;
import lombok.Data;

import javax.swing.*;
import java.util.List;

@Data
public class ControllerEquipo {
    private ViewEquipo view;
    private ModelEquipo modelEquipo;
    private EquipoService service;

    public ControllerEquipo(ViewEquipo viewEquipo, ModelEquipo modelEquipo) {
        this.view = viewEquipo;
        this.modelEquipo = modelEquipo;
        this.service= EquipoService.getInstance();
        mostrarEquipos();
        view.setModelEquipo(modelEquipo);
        view.setController(this);
    }


    public void mostrarEquipos(){
        List<Equipo> equipos = service.listar();
        modelEquipo.setEquiposOriginales(equipos);
    }

    // ========================== REGISTRAR EQUIPO =======================

    public void registrarEquipo() {

        String nombre = view.getNombreEquipo().getText().trim();
        String estadio = view.getEstadioNombre().getText().trim();
        String codigo = view.getAbreviaturaEquipo().getText().trim();

        // ===== VALIDACIONES UI =====
        if (nombre.isEmpty() || estadio.isEmpty() || codigo.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "Todos los campos son obligatorios",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        Equipo nuevo = new Equipo();
        nuevo.setNombre(nombre);
        nuevo.setEstadio(estadio);
        nuevo.setCodigo(codigo);

        try {
            service.registrarEquipo(nuevo);
            modelEquipo.setEquiposOriginales(service.listar());
            limpiarFormulario();

            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "Equipo registrado correctamente",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpiarFormulario() {
        view.getNombreEquipo().setText("");
        view.getEstadioNombre().setText("");
        view.getAbreviaturaEquipo().setText("");
    }


    // ========================== LISTAR EQUIPOS =========================
    public void mostrarEquiposDialogo() {

        var equipos = service.listar();

        if (equipos.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "No hay equipos registrados",
                    "Equipos",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("EQUIPOS REGISTRADOS\n\n");

        for (var e : equipos) {
            sb.append("Código: ").append(e.getCodigo()).append("\n");
            sb.append("Nombre: ").append(e.getNombre()).append("\n");
            sb.append("Estadio: ").append(e.getEstadio()).append("\n");
            sb.append("--------------------------\n");
        }

        JOptionPane.showMessageDialog(
                view.getPanelPrincipal(),
                sb.toString(),
                "Lista de Equipos",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


    //=======================EDITAR EQUIPO=======================

    public void filtrarPorNombre(String texto) {
        if (texto == null || texto.isBlank()) {
            modelEquipo.setEquipos(modelEquipo.getEquiposOriginales());
            return;
        }

        List<Equipo> filtrados = modelEquipo.getEquiposOriginales().stream()
                .filter(e -> e.getNombre().toLowerCase()
                        .contains(texto.toLowerCase()))
                .toList();

        modelEquipo.setEquipos(filtrados);
    }


    public void seleccionarEquipo(int row) {
        Equipo e = ((TableModelEquipo) view.getTablaEditarEquipo().getModel())
                .getRowAt(row);
        modelEquipo.setCurrent(e);
    }

    public void editarEquipo() {
        Equipo actual = modelEquipo.getCurrent();

        if (actual == null) {
            JOptionPane.showMessageDialog(null,
                    "Seleccione un equipo primero");
            return;
        }

        if (modelEquipo.getCurrent().getCodigo() == null) {
            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "Debe seleccionar un equipo primero"
            );
            return;
        }

        JTextField nombre = new JTextField(actual.getNombre());
        JTextField estadio = new JTextField(actual.getEstadio());
        JTextField codigo = new JTextField(actual.getCodigo());

        Object[] mensaje = {
                "Nombre:", nombre,
                "Estadio:", estadio,
                "Código:", codigo
        };

        int opcion = JOptionPane.showConfirmDialog(
                null,
                mensaje,
                "Editar Equipo",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (opcion == JOptionPane.OK_OPTION) {

            String nuevoNombre = nombre.getText().trim();
            String nuevoEstadio = estadio.getText().trim();
            String nuevoCodigo = codigo.getText().trim();

            // ===== VALIDACIONES UI =====
            if (nuevoNombre.isEmpty()
                    || nuevoEstadio.isEmpty()
                    || nuevoCodigo.isEmpty()) {

                JOptionPane.showMessageDialog(
                        view.getPanelPrincipal(),
                        "Todos los campos son obligatorios",
                        "Error de validación",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            actual.setNombre(nuevoNombre);
            actual.setEstadio(nuevoEstadio);
            actual.setCodigo(nuevoCodigo);

            service.editarEquipo(actual);
            modelEquipo.setEquiposOriginales(service.listar());
        }

    }

    //================= ELIMINAR EQUIPO ==================

    public void eliminarEquipo() {

        Equipo actual = modelEquipo.getCurrent();

        if (actual == null || actual.getCodigo() == null) {
            JOptionPane.showMessageDialog(
                    view.getPanelPrincipal(),
                    "Debe seleccionar un equipo primero",
                    "Eliminar equipo",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(
                view.getPanelPrincipal(),
                "¿Está seguro que desea eliminar el equipo:\n\n"
                        + actual.getNombre()
                        + " (" + actual.getCodigo() + ")?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (opcion == JOptionPane.YES_OPTION) {
            service.eliminarEquipo(actual.getCodigo());
            modelEquipo.setEquiposOriginales(service.listar());
            modelEquipo.setCurrent(null);
        }
    }






}
