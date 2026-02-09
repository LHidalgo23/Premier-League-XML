package Champions.persistence;

import Champions.modelo.Equipo;
import Champions.modelo.Partido;
import Champions.service.EquipoService;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/// Convierte Partido.xml a Partido

public class PartidoXMLRepository {

    private final String path = "data/Partidos.xml";

    private final XMLReader reader = new XMLReader();
    private final XMLWriter writer = new XMLWriter();

    private final EquipoService equipoService =
            EquipoService.getInstance();



    public List<Partido> obtenerTodos() {
        List<Partido> partidos = new ArrayList<>();
        Document doc = reader.read(path);

        NodeList nodes = doc.getElementsByTagName("partido");

        for (int i = 0; i < nodes.getLength(); i++) {
            Element e = (Element) nodes.item(i);

            Partido partido = new Partido();
            partido.setIdPartido(Integer.parseInt(getText(e, "idPartido")));


            Equipo local = equipoService.buscarPorCodigo(getText(e,"equipoLocal"));
            Equipo visitante = equipoService.buscarPorCodigo(getText(e,"equipoVisitante"));

            partido.setEquipoLocal(local);
            partido.setEquipoVisitante(visitante);

            partido.setGolesLocal(Integer.parseInt(getText(e, "golesLocal")));
            partido.setGolesVisitante(Integer.parseInt(getText(e, "golesVisitante")));
            partido.setFecha(LocalDate.parse(getText(e, "fecha")));
            partido.setJornada(Integer.parseInt(getText(e, "jornada")));
            partido.setResultado(Boolean.parseBoolean(getText(e, "resultado")));

            partidos.add(partido);
        }
        return partidos;
    }

    public void guardarTodos(List<Partido> partidos) {

        try {

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            Document doc = builder.newDocument();

            Element root = doc.createElement("partidos");
            doc.appendChild(root);

            for (Partido p : partidos) {

                Element partidoEl = doc.createElement("partido");

                append(doc, partidoEl, "idPartido",
                        String.valueOf(p.getIdPartido()));

                append(doc, partidoEl, "equipoLocal",
                        p.getEquipoLocal().getCodigo());

                append(doc, partidoEl, "equipoVisitante",
                        p.getEquipoVisitante().getCodigo());

                append(doc, partidoEl, "golesLocal",
                        String.valueOf(p.getGolesLocal()));

                append(doc, partidoEl, "golesVisitante",
                        String.valueOf(p.getGolesVisitante()));

                append(doc, partidoEl, "fecha",
                        p.getFecha().toString());

                append(doc, partidoEl, "jornada",
                        String.valueOf(p.getJornada()));

                append(doc, partidoEl, "resultado",
                        String.valueOf(p.isResultado()));

                root.appendChild(partidoEl);
            }

            writer.write(doc, path);

        } catch (Exception e) {
            throw new RuntimeException("Error creando XML de partidos", e);
        }
    }

    // =====================
    // BORRAR
    // =====================
    public void borrarTodos() {

        try {

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            Document doc = builder.newDocument();

            Element root = doc.createElement("partidos");
            doc.appendChild(root);

            writer.write(doc, path);

        } catch (Exception e) {
            throw new RuntimeException("Error borrando XML", e);
        }
    }

    // =====================
    private String getText(Element e, String tag) {
        return e.getElementsByTagName(tag)
                .item(0)
                .getTextContent();
    }

    private void append(
            Document doc,
            Element parent,
            String tag,
            String value) {

        Element el = doc.createElement(tag);
        el.setTextContent(value);
        parent.appendChild(el);
    }


}
