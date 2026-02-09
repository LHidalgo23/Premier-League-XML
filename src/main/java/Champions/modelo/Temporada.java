package Champions.modelo;


import lombok.Data;

import java.util.List;

@Data
public class Temporada {

    private String nombre;

    private List<Equipo> equipos;
    private List<Partido> partidos;

    private int puntosVictoria;
    private int puntosEmpate;
    private int puntosDerrota;

    /// Equipo

    public boolean registrarEquipo(Equipo equipo) {
        if (equipo == null) {
            return false;
        }
        for(Equipo equipo1 : equipos){
            if(equipo1.equals(equipo)) {
                return false;
            }
        }

        equipos.add(equipo);
        return true;
    }


    public boolean editarEquipo(Equipo equipoEditado) {
        if (equipoEditado == null) {
            return false;
        }
        for (Equipo equipo : equipos) {
            if (equipo.equals(equipoEditado)) {
                equipo.setCodigo(equipoEditado.getCodigo());
                equipo.setNombre(equipoEditado.getNombre());
                equipo.setEstadio(equipoEditado.getEstadio());
                equipo.setPartidosJugados(equipoEditado.getPartidosJugados());
                equipo.setPartidosGanados(equipoEditado.getPartidosGanados());
                equipo.setPartidosEmpatados(equipoEditado.getPartidosEmpatados());
                equipo.setPartidosPerdidos(equipoEditado.getPartidosPerdidos());
                equipo.setGolesFavor(equipoEditado.getGolesFavor());
                equipo.setGolesContra(equipoEditado.getGolesContra());
                equipo.setDiferenciaGoles(equipoEditado.getDiferenciaGoles());
                equipo.setPuntos(equipoEditado.getPuntos());
                return true;
            }

        }
        return false;
    }

    public boolean eliminarEquipo(Equipo equipoEliminado) {
        if (equipoEliminado == null) {
            return false;
        }
        for (Equipo equipo : equipos) {
            if (equipo.equals(equipoEliminado)) {
                equipos.remove(equipo);
                return true;
            }
        }
        return false;
    }

    /// Partido
    public boolean registrarPartido(Partido partido){
        if(partido == null){
            return false;
        }
        for(Partido partido1:partidos){
            if(partido1.equals(partido)){
                return false;
            }
        }
        partidos.add(partido);
        return true;
    }

}
