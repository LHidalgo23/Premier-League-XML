package Champions.presentation.MVC_Tabla;

import Champions.modelo.Equipo;
import Champions.presentation.AbstractTableModel;

import java.util.List;

public class TableModelTabla extends AbstractTableModel<Equipo> {

    public static final int NOMBRE = 0;
    public static final int PJ = 1;
    public static final int PG = 2;
    public static final int PE = 3;
    public static final int PP = 4;
    public static final int GF = 5;
    public static final int GC = 6;
    public static final int DG = 7;
    public static final int PUNTOS = 8;

    public TableModelTabla(int[] cols, List<Equipo> rows) {
        super(cols, rows);
    }

    @Override
    protected Object getPropertyAt(Equipo e, int col) {

        switch (cols[col]) {
            case NOMBRE: return e.getNombre();
            case PJ: return e.getPartidosJugados();
            case PG: return e.getPartidosGanados();
            case PE: return e.getPartidosEmpatados();
            case PP: return e.getPartidosPerdidos();
            case GF: return e.getGolesFavor();
            case GC: return e.getGolesContra();
            case DG: return e.getDiferenciaGoles();
            case PUNTOS: return e.getPuntos();
            default: return "";
        }
    }

    @Override
    protected void initColNames() {

        colNames = new String[9];

        colNames[NOMBRE] = "Equipo";
        colNames[PJ] = "PJ";
        colNames[PG] = "PG";
        colNames[PE] = "PE";
        colNames[PP] = "PP";
        colNames[GF] = "GF";
        colNames[GC] = "GC";
        colNames[DG] = "DG";
        colNames[PUNTOS] = "Pts";
    }
}
