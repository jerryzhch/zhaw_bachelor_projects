package ch.zhaw.pm3.checkmates.mvc.models;

import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessFieldControl;
import ch.zhaw.pm3.checkmates.mvc.controllers.controls.events.FieldSelectedEvent;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessPieceModel;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.PiecePlacementModel;
import ch.zhaw.pm3.checkmates.mvc.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.mvc.models.piece.properties.DirectionAndRangeProperty;
import ch.zhaw.pm3.checkmates.mvc.models.player.PlayerModel;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.scene.Node;

import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public class ChessGame {
    private final int playerCount;
    private final String[] players;
    private ChessFieldControl selectedField;
    private ChessBoardControl boardController;
    private GameConfigModel config;
    private Map<String, PlayerColor> playerToColor;

    private int turnCount = 0;

    EventHandler<FieldSelectedEvent> selectField = new EventHandler<>() {
        @Override
        public void handle(FieldSelectedEvent event) {
            if (selectedField == null && PlayerColor.values()[turnCount % playerCount] == event.getField().getPiece().get().getPlayer()) {
                setSelectedField(event);
            } else if (selectedField != null) {
                if (selectedField == event.getField()) {
                    // clicked same field
                    selectedField = null;
                    boardController.removeMovable();
                } else if (selectedField.getPiece().isPresent() && event.getField().getPiece().isPresent() &&
                        selectedField.getPiece().get().getPlayer() == event.getField().getPiece().get().getPlayer()) {
                    //clicked another of my pieces
                    setSelectedField(event);
                } else if (!event.getField().getStyleClass().contains("movable")) {
                    //clicked bad field unselecting
                    selectedField = null;
                    boardController.removeMovable();
                } else {
                    //clicked valid field
                    System.out.println("setting piece");
                    ChessPieceModel piece = selectedField.getPiece().get();
                    selectedField.removePiece();
                    selectedField = null;
                    event.getField().setPiece(piece);
                    piece.hasMoved();
                    boardController.removeMovable();
                    turnCount++;
                }
            } else {
                System.out.println("Wrong Color");
            }
        }
    };

    public ChessGame() throws IOException {
        this.config = new GameConfigModel();

        // get all of these infos froms user
        players = this.config.getPlayers().values()
                .stream()
                .map(PlayerModel::getName).toArray(String[]::new);
        playerCount = players.length;
        this.boardController = new ChessBoardControl(selectField);
        selectedField = null;
    }

    private void setSelectedField(FieldSelectedEvent event) {
        boardController.removeMovable();
        if (event.getField().getPiece().isPresent()) {
            selectedField = event.getField();
            System.out.println("field Selected");
            boardController.getChessField(event.getField().getColumn(), event.getField().getRow());
            PieceConfigModel pieceConfig = this.config.getPlayers().get(players[turnCount % playerCount]).getPieceConfig(event.getField().getPiece().get().getType());

            ObservableList<DirectionAndRangeProperty> movement = pieceConfig.getMovementProperties().directionsAndRangesProperty().get();
            ObservableList<DirectionAndRangeProperty> attacks = pieceConfig.getAttackProperties().directionsAndRangesProperty().get();

            int flipCoordinates = 1;

            if (turnCount % playerCount == 0) {
                flipCoordinates = -1;
            }

            setMovableFields(event, pieceConfig, flipCoordinates, movement);
            setAttackableField(event, attacks, flipCoordinates, pieceConfig);

            if (selectedField.getPiece().isPresent() && !selectedField.getPiece().get().getHasMoved()) {
                ObservableList<DirectionAndRangeProperty> alternateFirstMove = pieceConfig.getAlternativeFirstMoves().getDirectionsAndRanges();
                setMovableFields(event, pieceConfig, flipCoordinates, alternateFirstMove);
            }
        } else {
            selectedField = null;
        }
    }

    private void setMovableFields(FieldSelectedEvent event, PieceConfigModel pieceConfig, int flipCoordinates, ObservableList<DirectionAndRangeProperty> moves) {
        moves.forEach(entry -> {
            for (int i = entry.getRange().getMin(); i <= entry.getRange().getMax(); i++) {
                Optional<Node> f = boardController.getChessField(
                        event.getField().getRow() + (entry.getDirection().getX() * i) * flipCoordinates,
                        event.getField().getColumn() + (entry.getDirection().getY() * i) * flipCoordinates);

                if (f.isPresent() && !pieceConfig.getSkills().canIgnoreCollision() && ((ChessFieldControl) f.get()).getPiece().isPresent()) {
                    i = entry.getRange().getMax() + 1;
                } else f.ifPresent(node -> node.getStyleClass().add("movable"));
            }
        });
    }

    private void setAttackableField(FieldSelectedEvent event, ObservableList<DirectionAndRangeProperty> attacks, int flipCoordinates, PieceConfigModel pieceConfig) {
        attacks.forEach(entry -> {
            for (int i = entry.getRange().getMin(); i <= entry.getRange().getMax(); i++) {
                Optional<Node> f = boardController.getChessField(
                        event.getField().getRow() + (entry.getDirection().getX() * i) * flipCoordinates,
                        event.getField().getColumn() + (entry.getDirection().getY() * i) * flipCoordinates);

                if (f.isPresent()) {
                    ChessPieceModel piece = ((ChessFieldControl) f.get()).getPiece().isPresent() ? ((ChessFieldControl) f.get()).getPiece().get() : null;
                    if (piece != null) {
                        if (piece.getPlayer() != selectedField.getPiece().get().getPlayer()) {
                            f.get().getStyleClass().add("movable");
                            if (!pieceConfig.getSkills().canIgnoreCollision()) {
                                i = entry.getRange().getMax() + 1;
                            }
                        } else {
                            i = entry.getRange().getMax() + 1;
                        }
                    }
                } else {
                    //out of bounds
                    i = entry.getRange().getMax() + 1;
                }
            }
        });
    }

    public ChessBoardControl getBoard() {
        return boardController;
    }

    public GameConfigModel getConfig() {
        return config;
    }

    public PiecePlacementModel getPlacement() {
        return boardController.getBoard().getPlacement();
    }
}
