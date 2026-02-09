package Champions.presentation.MVC_Equipo;

import lombok.Data;

import javax.swing.*;

@Data
public class ViewEquipo {

    private JPanel panelPrincipal;
    private JTextField nombreEquipo;
    private JTextField estadioNombre;
    private JTextField abreviaturaEquipo;
    private JButton confirmarRegistro;

    private JTextField busquedaNombreparaEditarEquipo;
    private JScrollPane busquedaEquipoparaEditar;

    private JButton ListarEquipos;
    private JButton confirmarEditarEquipo;
    private JButton confirmarEliminarEquipo;

    private JTable tablaEditarEquipo;
    private JTable tablaEliminarEquipo;

    private TableModelEquipo tableModelEquipoEditar;
    private TableModelEquipo tableModelEquipoEliminar;

    /// MVC
    private ModelEquipo modelEquipo;
    private ControllerEquipo controller;


    // ======================
    // CONSTRUCTOR
    // ======================

    public ViewEquipo() {
        // NO usar controller aquí
    }

    public void setController(ControllerEquipo controller) {
        this.controller = controller;
        initController();
    }

    // ======================
    // ACCIONES DE BOTONES
    // ======================

    private void initController() {
        configurarFiltroBusqueda();
        configurarSeleccionTabla();
        ListarEquipos.addActionListener(e -> controller.mostrarEquiposDialogo());
        confirmarEditarEquipo.addActionListener(e -> controller.editarEquipo());
        confirmarEliminarEquipo.addActionListener(e->controller.eliminarEquipo());
        confirmarRegistro.addActionListener(e -> controller.registrarEquipo());

    }

    //LLenar tablas

    public void setModelEquipo(ModelEquipo modelEquipo) {
        this.modelEquipo = modelEquipo;

        int[] cols = {
                TableModelEquipo.NOMBRE,
                TableModelEquipo.ESTADIO,
                TableModelEquipo.CODIGO
        };

        tableModelEquipoEditar = new TableModelEquipo(cols, modelEquipo.getEquipos());

        tablaEditarEquipo.setModel(tableModelEquipoEditar);

        modelEquipo.addPropertyChangeListener(evt -> {
            if (ModelEquipo.EQUIPOS.equals(evt.getPropertyName())) {
                tableModelEquipoEditar.setRows(modelEquipo.getEquipos());
            }
        });
    }


    // ==================EDITAR EQUIPO ===================


    private void configurarFiltroBusqueda() {
        busquedaNombreparaEditarEquipo.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

                    private void filtrar() {
                        if (controller != null) {
                            controller.filtrarPorNombre(
                                    busquedaNombreparaEditarEquipo.getText()
                            );
                        }
                    }

                    @Override
                    public void insertUpdate(javax.swing.event.DocumentEvent e) {
                        filtrar();
                    }

                    @Override
                    public void removeUpdate(javax.swing.event.DocumentEvent e) {
                        filtrar();
                    }

                    @Override
                    public void changedUpdate(javax.swing.event.DocumentEvent e) {
                        filtrar();
                    }
                }
        );
    }

    private void configurarSeleccionTabla() {
        tablaEditarEquipo.getSelectionModel()
                .addListSelectionListener(e -> {
                    if (!e.getValueIsAdjusting()) {
                        int row = tablaEditarEquipo.getSelectedRow();
                        if (row >= 0) {
                            controller.seleccionarEquipo(row);
                        }
                    }
                });
    }

}
