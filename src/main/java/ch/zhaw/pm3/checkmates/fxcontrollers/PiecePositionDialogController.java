package ch.zhaw.pm3.checkmates.fxcontrollers;

import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
import ch.zhaw.pm3.checkmates.models.player.Player;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class PiecePositionDialogController extends GridPane {
    @FXML
    public GridPane board;

    private GameConfiguratorController gameConfiguratorController;
    private PiecePositions piecePositions;
    private Stage newWindow;
    private Player playerConfig;

    public void setMainWindow(GameConfiguratorController gameConfiguratorController) {

        this.gameConfiguratorController = gameConfiguratorController;
    }

    private void createBoard() {
        for (int i = 0; i < 4; i++) {
            GridPane row = new GridPane();
            for (int j = 0; j < 8; j++) {
                Pane field = new Pane();
                field.getStyleClass().add("chessField");
                field.getStyleClass().add("backgroundcolor");

                TextField textField = new TextField();
                textField.setText(piecePositions.getPiece(j, i));
                field.getChildren().add(textField);
                //TODO contextmenu set piece


                row.addColumn(j, field);
            }
            board.addRow(i, row);
        }
    }

    public void setStage(Stage newWindow) {
        this.newWindow = newWindow;
    }

    public void save(MouseEvent e) {
        String[][] s = new String[8][4];
        for (int i = 0; i < board.getChildren().size(); i++) {
            for (int j = 0; j < 8; j++) {
                s[j][i] = ((TextField) ((Pane) ((GridPane) board.getChildren().get(i)).getChildren().get(j)).getChildren().get(0)).getText();
            }
        }
        this.playerConfig.setStartingPosition(new PiecePositions(s));

        newWindow.close();
    }

    public void setPlayer(Player playerConfig) {
        this.playerConfig = playerConfig;
        this.piecePositions = playerConfig.getStartingPositions();
        createBoard();
    }
}
