package Champions.presentation.MVC_Equipo;

import Champions.modelo.Equipo;
import Champions.presentation.AbstractTableModel;


import java.util.List;


public class TableModelEquipo extends AbstractTableModel <Equipo>{

    /// Metodos de la clase table model

    public TableModelEquipo(int [] cols, List<Equipo> rows){ super (cols,rows);}
    public static final int NOMBRE = 0;
    public static final int ESTADIO = 1;
    public static final int CODIGO= 2;

    @Override
    protected Object getPropertyAt(Equipo equipo, int col){
        switch(cols[col]){
            case NOMBRE:
                return equipo.getNombre();
            case ESTADIO:
                return equipo.getEstadio();
            case CODIGO:
                return equipo.getCodigo();
            default:
                return "";
        }
    }

    @Override
    protected void initColNames(){
        colNames = new String[3];
        colNames[NOMBRE] = "Nombre";
        colNames[ESTADIO] = "Estadio";
        colNames[CODIGO] = "Codigo";


    }

}
