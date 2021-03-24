package Utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

public class ViewLoader {

    public static <T extends Parent> void load(T component) throws IOException {
        FXMLLoader loader = new FXMLLoader();
        loader.setRoot(component);
        loader.setControllerFactory(theClass -> component);
        String fileName = component.getClass().getSimpleName() + ".fxml";
        fileName = fileName.replace("Controller","");
        loader.load(component.getClass().getResourceAsStream("/fxml/" + fileName));
    }

}
