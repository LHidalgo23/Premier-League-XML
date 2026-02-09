package Champions.persistence;

import Champions.modelo.Equipo;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.util.ArrayList;
import java.util.List;

/// Convierte Equipos.xml <-> List<Equipo>
public class EquipoXMLRepository {

    private final String path = "data/Equipos.xml";
    private final XMLReader reader = new XMLReader();
    private final XMLWriter writer = new XMLWriter();

    // ===================== LECTURA =====================

    public List<Equipo> obtenerTodos() {
        List<Equipo> equipos = new ArrayList<>();
        Document doc = reader.read(path);

        NodeList nodes = doc.getElementsByTagName("equipo");

        for (int i = 0; i < nodes.getLength(); i++) {
            Element e = (Element) nodes.item(i);

            Equipo equipo = new Equipo();
            equipo.setCodigo(getText(e, "codigo"));
            equipo.setNombre(getText(e, "nombre"));
            equipo.setEstadio(getText(e, "estadio"));

            equipo.setPartidosJugados(Integer.parseInt(getText(e, "partidosJugados")));
            equipo.setPartidosGanados(Integer.parseInt(getText(e, "partidosGanados")));
            equipo.setPartidosEmpatados(Integer.parseInt(getText(e, "partidosEmpatados")));
            equipo.setPartidosPerdidos(Integer.parseInt(getText(e, "partidosPerdidos")));

            equipo.setGolesFavor(Integer.parseInt(getText(e, "golesFavor")));
            equipo.setGolesContra(Integer.parseInt(getText(e, "golesContra")));
            equipo.setDiferenciaGoles(Integer.parseInt(getText(e, "diferenciaGoles")));
            equipo.setPuntos(Integer.parseInt(getText(e, "puntos")));

            equipos.add(equipo);
        }
        return equipos;
    }

    public Equipo buscarPorCodigo(String codigo) {
        return obtenerTodos().stream()
                .filter(e -> e.getCodigo().equals(codigo))
                .findFirst()
                .orElse(null);
    }

    // ===================== Guarda todos los cambios y los manda al xml ==========

    public void guardarTodos(List<Equipo> equipos) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            Element root = doc.createElement("equipos");
            doc.appendChild(root);

            for (Equipo equipo : equipos) {
                Element eEquipo = doc.createElement("equipo");

                append(doc, eEquipo, "codigo", equipo.getCodigo());
                append(doc, eEquipo, "nombre", equipo.getNombre());
                append(doc, eEquipo, "estadio", equipo.getEstadio());

                append(doc, eEquipo, "partidosJugados", String.valueOf(equipo.getPartidosJugados()));
                append(doc, eEquipo, "partidosGanados", String.valueOf(equipo.getPartidosGanados()));
                append(doc, eEquipo, "partidosEmpatados", String.valueOf(equipo.getPartidosEmpatados()));
                append(doc, eEquipo, "partidosPerdidos", String.valueOf(equipo.getPartidosPerdidos()));

                append(doc, eEquipo, "golesFavor", String.valueOf(equipo.getGolesFavor()));
                append(doc, eEquipo, "golesContra", String.valueOf(equipo.getGolesContra()));
                append(doc, eEquipo, "diferenciaGoles", String.valueOf(equipo.getDiferenciaGoles()));
                append(doc, eEquipo, "puntos", String.valueOf(equipo.getPuntos()));

                root.appendChild(eEquipo);
            }

            writer.write(doc, path);

        } catch (Exception e) {
            throw new RuntimeException("Error guardando Equipos.xml", e);
        }
    }

    // ===================== HELPERS =====================

    private String getText(Element e, String tag) {
        return e.getElementsByTagName(tag).item(0).getTextContent();
    }

    private void append(Document doc, Element parent, String tag, String value) {
        Element e = doc.createElement(tag);
        e.appendChild(doc.createTextNode(value));
        parent.appendChild(e);
    }
}
