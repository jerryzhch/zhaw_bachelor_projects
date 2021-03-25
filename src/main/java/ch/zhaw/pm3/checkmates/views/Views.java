package ch.zhaw.pm3.checkmates.views;

public enum Views {
    ChessBoard("ChessBoard.fxml"),
    ChessField("ChessField.fxml"),
    DynamicMode("DynamicMode.fxml"),
    GameModeSelection("GameModeSelection.fxml"),
    ;
    private final String path;

    Views(String path) {
        this.path = "fxml/"+path;
    }

    public String getPath(){
        return path;
    }
}