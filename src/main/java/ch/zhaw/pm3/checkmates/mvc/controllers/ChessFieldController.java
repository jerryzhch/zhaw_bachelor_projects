package ch.zhaw.pm3.checkmates.mvc.controllers;


import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;

public class ChessFieldController {

    @FXML
    private void handleOnMouseClicked(MouseEvent event) {
        System.out.println("You clicked");
    }
}
