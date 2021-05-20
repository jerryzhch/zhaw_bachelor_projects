package ch.zhaw.pm3.checkmates.fxcontrollers;

import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
import ch.zhaw.pm3.checkmates.models.player.Player;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.stage.Popup;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controller to do Dynamic Mode Configuration - Piece Position
 *
 * @author nitscman
 */
public class PiecePositionDialogController extends GridPane {
    private final Logger LOGGER = Logger.getLogger(PiecePositionDialogController.class.getName());

    @FXML
    public GridPane board;

    private GameConfiguratorController gameConfiguratorController;
    private PiecePositions piecePositions;
    private Player playerConfig;
    private Popup stage;

    public void setMainWindow(GameConfiguratorController gameConfiguratorController) {
        this.gameConfiguratorController = gameConfiguratorController;
    }

    public void setPopUp(Popup popup) {
        this.stage = popup;
    }

    public void btnCancelClick(MouseEvent mouseEvent) {
        gameConfiguratorController.enableBody();
        stage.hide();
    }

    /**
     * @param e FXML MouesEvent
     */
    public void save(MouseEvent e) {
        String[][] s = new String[8][4];
        boolean hasKing = false;
        for (int i = 0; i < board.getChildren().size(); i++) {
            for (int j = 0; j < 8; j++) {
                String pieceNotation = ((TextField) ((Pane) ((GridPane) board.getChildren().get(i)).getChildren().get(j)).getChildren().get(0)).getText();
                s[j][i] = pieceNotation;
                if (pieceNotation.startsWith("K")) {
                    hasKing = true;
                }
            }
        }
        if (hasKing) {
            this.playerConfig.setStartingPosition(new PiecePositions(s));
            gameConfiguratorController.enableBody();
            stage.hide();
        } else {
            LOGGER.log(Level.FINER, "Player has no King");
        }
    }

    public void setPlayer(Player playerConfig) {
        this.playerConfig = playerConfig;
        this.piecePositions = playerConfig.getStartingPositions();
        createBoard();
    }

    private TextFormatter<String> createPieceShortHandOnlyFormatter() {
        return new TextFormatter<>((change) -> {
            if (change.getControlNewText().matches("(([PBRKHQ])?|([PBRKHQ]).*)")) {
                return change;
            } else {
                return null;
            }
        });
    }

    private void createBoard() {
        for (int i = 0; i < 4; i++) {
            GridPane row = new GridPane();

            for (int j = 0; j < 8; j++) {
                HBox field = new HBox();
                field.getStyleClass().add("cell");

                TextField textField = new TextField();
                textField.getStyleClass().add("cell-content");
                textField.setText(piecePositions.getPiece(j, i));
                textField.setTextFormatter(createPieceShortHandOnlyFormatter());
                field.getChildren().add(textField);

                row.addColumn(j, field);
            }
            board.addRow(i, row);
        }
    }

}
