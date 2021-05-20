package ch.zhaw.pm3.checkmates.enums;

/**
 * ViewType for the different fxml files paths
 *
 * @author acharsaf
 */
public enum ViewType {
    ChessBoard("ChessBoard.fxml"),
    ChessField("ChessField.fxml"),
    GameModeSelection("GameModeSelection.fxml"),
    NewConfigDialog("NewConfigDialog.fxml"),
    GameConfigurator("GameConfigurator.fxml"),
    GameCreationDialog("GameCreationDialog.fxml"),
    MoveAdjustmentDialog("MoveAdjustmentDialog.fxml"),
    PiecePositionDialog("PiecePositionDialog.fxml");

    private final String path;

    ViewType(String path) {
        this.path = "fxml/" + path;
    }

    public String getPath() {
        return path;
    }

}