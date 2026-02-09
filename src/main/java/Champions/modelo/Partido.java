package Champions.modelo;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Partido {

    private int idPartido;

    private Equipo equipoLocal;
    private Equipo equipoVisitante;

    private int golesLocal;
    private int golesVisitante;

    private LocalDate fecha;
    private int jornada;

    private boolean resultado;

}