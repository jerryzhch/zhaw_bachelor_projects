package ch.zhaw.pm3.checkmates.utils;

import ch.zhaw.pm3.checkmates.App;
import ch.zhaw.pm3.checkmates.enums.ViewType;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

public class ViewLoader<T> {

    private Parent parent;
    private T controller;

    /**
     * Loads the corresponding controller classes
     *
     * @param path path to resource
     * @throws IOException file not found
     */
    public ViewLoader(String path) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getClassLoader().getResource(path));
        parent = loader.load();
        controller = loader.getController();
    }

    public Parent getRoot() {
        return parent;
    }

    public T getController() {
        return controller;
    }

    public static <T extends Parent> void load(T component, ViewType v) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getClassLoader().getResource(v.getPath()));
        loader.setRoot(component);
        loader.setControllerFactory(clazz -> component);
        loader.load();
    }
}
