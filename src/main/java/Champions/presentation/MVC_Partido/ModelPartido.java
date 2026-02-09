package Champions.presentation.MVC_Partido;


import Champions.modelo.Partido;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ModelPartido {

    private List<Partido> partidos = new ArrayList<>();

    private int jornadaActual = 1;

    private TableModelPartido tableModel = new TableModelPartido();


    public void mostrarJornada(List<Partido> lista) {
        tableModel.setPartidos(lista);
    }

}
