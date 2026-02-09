package Champions.service;

import Champions.modelo.Equipo;
import Champions.persistence.EquipoXMLRepository;

import java.util.ArrayList;
import java.util.List;

public class EquipoService {

    private static EquipoService instance;
    private final EquipoXMLRepository repository;
    private final List<Equipo> equipos;

    // ===================== SINGLETON =====================

    public EquipoService() {
        repository = new EquipoXMLRepository();
        equipos = new ArrayList<>(repository.obtenerTodos());
    }

    public static EquipoService getInstance() {
        if (instance == null) {
            instance = new EquipoService();
        }
        return instance;
    }



    // ===================== API PÚBLICA =====================
    // Para devolver todos los equipos, busqueda.


    public List<Equipo> listar() {
        return new ArrayList<>(equipos);
    }

    public void recargarDesdeXML() {
        equipos.clear();
        equipos.addAll(repository.obtenerTodos());
    }

    public Equipo buscarPorCodigo(String codigo) {

        return equipos.stream()
                .filter(e -> e.getCodigo().equalsIgnoreCase(codigo))
                .findFirst()
                .orElse(null);
    }




    // ===================== REGISTRAR EQUIPO=====================


    public void registrarEquipo(Equipo equipo) {

        if (equipo == null) {
            throw new IllegalArgumentException("Equipo no puede ser null");
        }

        if (existeCodigo(equipo.getCodigo())) {
            throw new IllegalArgumentException(
                    "Ya existe un equipo con el código: " + equipo.getCodigo()
            );
        }

        inicializarEstadisticas(equipo);

        equipos.add(equipo);
        repository.guardarTodos(equipos);
    }

    // ===================== EDITAR EQUIPO  =====================

    public void editarEquipo(Equipo equipo) {

        if (equipo == null) {
            throw new IllegalArgumentException("Equipo no puede ser null");
        }

        Equipo existente = equipos.stream()
                .filter(e -> e.getCodigo().equalsIgnoreCase(equipo.getCodigo()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("El codigo no existe")
                );

        existente.setNombre(equipo.getNombre());
        existente.setEstadio(equipo.getEstadio());

        repository.guardarTodos(equipos); /// Linea importante donde se guarda todo en el XML
    }

    // ===================== ELIMINAR EQUIPO =====================

    public void eliminarEquipo(String codigo) {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Código inválido");
        }

        boolean eliminado = equipos.removeIf(
                e -> e.getCodigo().equalsIgnoreCase(codigo)
        );

        if (!eliminado) {
            throw new IllegalArgumentException("El codigo no existe");
        }

        repository.guardarTodos(equipos);
    }


    // ===================== REGLAS INTERNAS =====================

    private boolean existeCodigo(String codigo) {
        return equipos.stream()
                .anyMatch(e -> e.getCodigo().equalsIgnoreCase(codigo));
    }

    private void inicializarEstadisticas(Equipo e) {
        e.setPartidosJugados(0);
        e.setPartidosGanados(0);
        e.setPartidosEmpatados(0);
        e.setPartidosPerdidos(0);
        e.setGolesFavor(0);
        e.setGolesContra(0);
        e.setDiferenciaGoles(0);
        e.setPuntos(0);
    }

    public void resetearEstadisticas() {

        for (Equipo e : equipos) {

            e.setPartidosJugados(0);
            e.setPartidosGanados(0);
            e.setPartidosEmpatados(0);
            e.setPartidosPerdidos(0);

            e.setGolesFavor(0);
            e.setGolesContra(0);
            e.setDiferenciaGoles(0);

            e.setPuntos(0);
        }

        // Persistimos al XML
        repository.guardarTodos(equipos);
    }

    public void guardarCambios() {
        repository.guardarTodos(equipos);
    }
}
