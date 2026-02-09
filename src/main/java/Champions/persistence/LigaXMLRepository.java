package Champions.persistence;

import Champions.modelo.Temporada;
import org.w3c.dom.*;


/// Convierte temporada.xml a temporada en este caso es el ismo lo que cambia es el nombre de la clase

public class LigaXMLRepository {

    private final String path = "data/Temporada.xml";
    private final XMLReader reader = new XMLReader();

    public Temporada cargar() {
        Document doc = reader.read(path);
        Element root = doc.getDocumentElement();

        Temporada liga = new Temporada();
        liga.setNombre(getText(root, "nombre"));

        liga.setPuntosVictoria(Integer.parseInt(
                getText((Element) root.getElementsByTagName("reglas").item(0), "puntosVictoria")
        ));
        liga.setPuntosEmpate(Integer.parseInt(
                getText((Element) root.getElementsByTagName("reglas").item(0), "puntosEmpate")
        ));
        liga.setPuntosDerrota(Integer.parseInt(
                getText((Element) root.getElementsByTagName("reglas").item(0), "puntosDerrota")
        ));

        return liga;
    }

    private String getText(Element e, String tag) {
        return e.getElementsByTagName(tag).item(0).getTextContent();
    }
}
