package ch.zhaw.pm3.checkmates.utils;

import ch.zhaw.pm3.checkmates.App;
import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.services.ChessGameLogic;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * the main class of the application
 *
 * @author acharsaf
 */
public class ViewLoader<T> {
    private static final Logger LOGGER = Logger.getLogger(ChessGameLogic.class.getName());
    private final Parent parent;
    private final T controller;

    /**
     * Loads the corresponding controller classes
     *
     * @param path path to resource
     * @throws IOException file not found
     */
    public ViewLoader(String path) throws IOException {
        LOGGER.log(Level.INFO, "View loader was initialized and view gets loaded");
        FXMLLoader loader = new FXMLLoader(App.class.getClassLoader().getResource(path));
        parent = loader.load();
        controller = loader.getController();
    }

    /**
     * Loads the specified control class
     *
     * @param component the specified control
     * @param v         the specified view type from the enum
     * @param <T>       generic Type that enforces inheritance from Parent
     * @throws IOException
     */
    public static <T extends Parent> void load(T component, ViewType v) throws IOException {
        LOGGER.log(Level.INFO, "Loading view static");
        FXMLLoader loader = new FXMLLoader(App.class.getClassLoader().getResource(v.getPath()));
        loader.setRoot(component);
        loader.setControllerFactory(clazz -> component);
        loader.load();
    }

    /**
     * gets the specified Root Object of the Controller
     *
     * @return
     */
    public Parent getRoot() {
        LOGGER.log(Level.INFO, "getting Root from ViewLoader");
        return parent;
    }

    /**
     * gets the specified controller
     *
     * @return returns the specified Controller
     */
    public T getController() {
        LOGGER.log(Level.INFO, "getting Controller from ViewLoader");
        return controller;
    }
}
