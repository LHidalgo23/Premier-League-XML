package Champions.persistence;

import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

/// Lee un XML y devuelve un Document

public class XMLReader {

    public Document read(String path) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            return builder.parse(new File(path));
        } catch (Exception e) {
            throw new RuntimeException("Error leyendo XML: " + path, e);
        }
    }
}
