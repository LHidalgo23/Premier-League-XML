package Champions.service;

import Champions.modelo.Equipo;
import Champions.modelo.Partido;
import Champions.persistence.PartidoXMLRepository;

import java.time.LocalDate;
import java.util.*;

public class PartidoService {

    private final PartidoXMLRepository partidoXMLRepository = new PartidoXMLRepository();
    private final EquipoService equipoService = EquipoService.getInstance();

    public void guardarCalendario(List<Partido> partidos) {
        partidoXMLRepository.guardarTodos(partidos);
    }

    public void eliminarCalendario() {
        partidoXMLRepository.borrarTodos();
        equipoService.resetearEstadisticas();
    }

    public List<Partido> obtenerCalendarioGuardado() {
        return partidoXMLRepository.obtenerTodos();
    }

    public boolean existeCalendario() {
        return !partidoXMLRepository.obtenerTodos().isEmpty();
    }

    public List<Partido> generarCalendarioPremier(List<Equipo> equipos) {

        List<Equipo> lista = new ArrayList<>(equipos);

        // Si son impares, agregamos comodín
        if (lista.size() % 2 != 0) {
            lista.add(null);
        }

        int n = lista.size();
        int jornadas = n - 1;
        int partidosPorJornada = n / 2;

        List<Partido> calendario = new ArrayList<>();
        int id = 1;

        for (int j = 1; j <= jornadas; j++) {

            for (int i = 0; i < partidosPorJornada; i++) {

                Equipo local = lista.get(i);
                Equipo visitante = lista.get(n - 1 - i);

                if (local != null && visitante != null) {

                    Partido p = new Partido();
                    p.setFecha(LocalDate.now());
                    p.setIdPartido(id++);
                    p.setEquipoLocal(local);
                    p.setEquipoVisitante(visitante);
                    p.setJornada(j);
                    p.setResultado(false);

                    calendario.add(p);
                }
            }

            // rotación (excepto el primero)
            Equipo fijo = lista.get(0);
            List<Equipo> rotar = lista.subList(1, n);
            Collections.rotate(rotar, 1);
            lista.set(0, fijo);
        }

        return calendario;
    }

    public void aplicarResultado(Partido p) {

        // Evitar aplicar dos veces
        if (p.isResultado()) {
            return;
        }

        Equipo local = equipoService.buscarPorCodigo(
                p.getEquipoLocal().getCodigo()
        );

        Equipo visitante = equipoService.buscarPorCodigo(
                p.getEquipoVisitante().getCodigo()
        );
        int gl = p.getGolesLocal();
        int gv = p.getGolesVisitante();

        // Partidos jugados
        local.setPartidosJugados(local.getPartidosJugados() + 1);
        visitante.setPartidosJugados(visitante.getPartidosJugados() + 1);

        // Goles
        local.setGolesFavor(local.getGolesFavor() + gl);
        local.setGolesContra(local.getGolesContra() + gv);

        visitante.setGolesFavor(visitante.getGolesFavor() + gv);
        visitante.setGolesContra(visitante.getGolesContra() + gl);

        // Diferencia
        local.setDiferenciaGoles(
                local.getGolesFavor() - local.getGolesContra());

        visitante.setDiferenciaGoles(
                visitante.getGolesFavor() - visitante.getGolesContra());

        // Resultado
        if (gl > gv) {

            local.setPartidosGanados(local.getPartidosGanados() + 1);
            visitante.setPartidosPerdidos(visitante.getPartidosPerdidos() + 1);

            local.setPuntos(local.getPuntos() + 3);

        } else if (gv > gl) {

            visitante.setPartidosGanados(
                    visitante.getPartidosGanados() + 1);

            local.setPartidosPerdidos(
                    local.getPartidosPerdidos() + 1);

            visitante.setPuntos(visitante.getPuntos() + 3);

        } else {

            local.setPartidosEmpatados(
                    local.getPartidosEmpatados() + 1);

            visitante.setPartidosEmpatados(
                    visitante.getPartidosEmpatados() + 1);

            local.setPuntos(local.getPuntos() + 1);
            visitante.setPuntos(visitante.getPuntos() + 1);
        }

        // Marcar partido como jugado
        p.setResultado(true);
        equipoService.guardarCambios();
    }

    public void simularJornada(List<Partido> partidosJornada,
                               int cantidadPendientes) {

        Random rand = new Random();

        Collections.shuffle(partidosJornada);

        int simulados = partidosJornada.size() - cantidadPendientes;


        for (int i = 0; i < simulados; i++) {

            Partido p = partidosJornada.get(i);

            int gl = rand.nextInt(6);
            int gv = rand.nextInt(6);

            p.setGolesLocal(gl);
            p.setGolesVisitante(gv);

            aplicarResultado(p);
        }
    }

    public int obtenerJornadaPendiente() {

        List<Partido> partidos = partidoXMLRepository.obtenerTodos();

        return partidos.stream()
                .filter(p -> !p.isResultado())
                .mapToInt(Partido::getJornada)
                .min()
                .orElse(-1); // ya terminó
    }



}
