package Champions.persistence;

import org.w3c.dom.Document;

import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;


/// ESCRIBE un Document a un archivo

public class XMLWriter {

    public void write(Document document, String path) {
        try {
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.transform(
                    new DOMSource(document),
                    new StreamResult(new File(path))
            );
        } catch (Exception e) {
            throw new RuntimeException("Error escribiendo XML: " + path, e);
        }
    }
}
