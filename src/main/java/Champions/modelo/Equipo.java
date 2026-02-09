package Champions.modelo;

import lombok.Data;

@Data
public class Equipo {

    private String nombre;
    private String estadio;
    private String codigo;

    private int partidosJugados;
    private int partidosGanados;
    private int partidosEmpatados;
    private int partidosPerdidos;

    private int golesFavor;
    private int golesContra;
    private int diferenciaGoles;

    private int puntos;


}
