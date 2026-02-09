package Champions.presentation.MVC_Tabla;

import lombok.Data;

import javax.swing.*;
@Data
public class ViewTabla {
    private JTable tabledeTablaPosiciones;
    private JScrollPane scrollTablaPosiciones;
    private JPanel panelPrincipal;

    private TableModelTabla tableModel;
    private ModelTabla model;
    private ControllerTabla controller;



    public void setModel(ModelTabla m) {

        this.model = m;

        int[] cols = {
                TableModelTabla.NOMBRE,
                TableModelTabla.PJ,
                TableModelTabla.PG,
                TableModelTabla.PE,
                TableModelTabla.PP,
                TableModelTabla.GF,
                TableModelTabla.GC,
                TableModelTabla.DG,
                TableModelTabla.PUNTOS
        };

        tableModel = new TableModelTabla(cols, model.getEquipos());

        tabledeTablaPosiciones.setModel(tableModel);

        model.addPropertyChangeListener(evt -> {

            if (ModelTabla.EQUIPOS.equals(evt.getPropertyName())) {
                tableModel.setRows(model.getEquipos());
            }
        });
    }

}

