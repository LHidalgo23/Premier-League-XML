package Champions.presentation.MVC_Equipo;

import Champions.modelo.Equipo;

import Champions.presentation.AbstractModel;
import lombok.Data;

import java.beans.PropertyChangeListener;
import java.util.LinkedList;
import java.util.List;

@Data
public class ModelEquipo extends AbstractModel {
    Equipo current;
    List<Equipo> equipos;
    List<Equipo> equiposOriginales;

    public static final String CURRENT = "current";
    public static final String EQUIPOS = "equipos";

    //Constructor

    public ModelEquipo(){
        current = new Equipo();
        equipos = new LinkedList<>();
        equiposOriginales = new LinkedList<>();
    }

    // Getters y setters

    public void setCurrent(Equipo current){
        this.current = current;
        firePropertyChange(CURRENT);
    }

    public void setEquipos(List<Equipo> equipos) {
        this.equipos = equipos;
        firePropertyChange(EQUIPOS);
    }

    public void setEquiposOriginales(List<Equipo> lista) {
        this.equiposOriginales = lista;
        this.equipos = new LinkedList<>(lista); // sincroniza
        firePropertyChange(EQUIPOS);
    }


    @Override
    public void addPropertyChangeListener(PropertyChangeListener listener){
        super.addPropertyChangeListener(listener);
        firePropertyChange(CURRENT);
        firePropertyChange(EQUIPOS);
    }


}
