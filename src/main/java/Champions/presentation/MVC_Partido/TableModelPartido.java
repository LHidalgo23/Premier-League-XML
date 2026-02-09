package Champions.presentation.MVC_Partido;

import Champions.modelo.Partido;

import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TableModelPartido extends AbstractTableModel {

    private final String[] columnas = {
            "ID",
            "Jornada",
            "Fecha",
            "Local",
            "Visitante",
            "Goles L",
            "Goles V",
            "Jugado"
    };

    private List<Partido> partidos = new ArrayList<>();

    public void setPartidos(List<Partido> partidos) {
        this.partidos = partidos;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return partidos.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {

        Partido p = partidos.get(rowIndex);

        return switch (columnIndex) {
            case 0 -> p.getIdPartido();
            case 1 -> p.getJornada();
            case 2 -> p.getFecha() == null ? "" :
                    p.getFecha().format(DateTimeFormatter.ISO_DATE);
            case 3 -> p.getEquipoLocal().getNombre();
            case 4 -> p.getEquipoVisitante().getNombre();
            case 5 -> p.getGolesLocal();
            case 6 -> p.getGolesVisitante();
            case 7 -> p.isResultado() ? "Sí" : "No";
            default -> "";
        };
    }
    public Partido getPartidoAt(int row) {
        return partidos.get(row);
    }
}