package ch.zhaw.pm3.checkmates.enums;

/**
 * ViewType for the different fxml files paths
 *
 * @author acharsaf
 */
public enum ViewType {
    ChessBoard("ChessBoard.fxml"),
    ChessField("ChessField.fxml"),
    DynamicMode("DynamicMode.fxml"),
    GameModeSelection("GameModeSelection.fxml"),
    GameCreationDialog("GameCreationDialog.fxml");
    private final String path;

    ViewType(String path) {
        this.path = "fxml/" + path;
    }

    public String getPath() {
        return path;
    }
}