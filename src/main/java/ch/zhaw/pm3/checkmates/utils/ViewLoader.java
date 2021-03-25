package ch.zhaw.pm3.checkmates.utils;

import ch.zhaw.pm3.checkmates.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

public class ViewLoader<T> {

    private Parent parent = null;
    private T controller = null;

    /**
     * Loads the corresponding controller classes
     * @param path
     * @throws IOException
     */
    public ViewLoader(String path) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getClassLoader().getResource(path));
        parent = (Parent)loader.load();
        controller = (T)loader.getController();
    }

    public Parent getRoot(){
        return parent;
    }

    public T getController(){
        return controller;
    }

    public static <T extends Parent> void load(T component) throws IOException {
        String fileName = component.getClass().getSimpleName() + ".fxml";
        fileName = fileName.replace("Control","");
        FXMLLoader loader = new FXMLLoader(Main.class.getClassLoader().getResource("fxml/" + fileName));
        loader.setRoot(component);
        loader.load();
    }

    public static <T extends Parent> void load(T component, String name) {
        String fileName = name + ".fxml";
        fileName = fileName.replace("Control","");
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getClassLoader().getResource("fxml/" + fileName));
            loader.setRoot(component);
            loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
