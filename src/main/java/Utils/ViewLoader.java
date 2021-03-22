package Utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;
import java.io.InputStream;

public class ViewLoader {

    public static <T extends Parent> void load(T component) {
        FXMLLoader loader = new FXMLLoader();
        // loader.setRoot(component);
        loader.setControllerFactory(theClass -> component);

        String fileName = component.getClass().getSimpleName() + ".fxml";
        //TODO: Figure this out
        try {
            InputStream i = component.getClass().getResourceAsStream("/"+fileName);
            loader.load(i);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
