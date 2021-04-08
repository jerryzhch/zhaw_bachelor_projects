package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.events.FieldSelectedEvent;
import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessFieldControl;
import ch.zhaw.pm3.checkmates.mvc.models.GameConfigModel;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessPieceModel;
import ch.zhaw.pm3.checkmates.mvc.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.mvc.models.piece.properties.DirectionAndRangeProperty;
import ch.zhaw.pm3.checkmates.mvc.models.player.PlayerModel;
import javafx.collections.ObservableList;
import javafx.scene.Node;

import java.util.Optional;


/**
 * Handles GameLogic of a ChessGame
 *
 * @author nitscman
 */
public class ChessGameLogic {
    private ChessFieldControl selectedField;
    private ChessBoardControl boardController;
    private int turnCount = 0;
    private int playerCount = 2;
    private GameConfigModel config;
    private String[] players;

    //TODO Let Board handle setting classes on fields
    public ChessGameLogic(int turnCount, GameConfigModel config) {
        super();
        this.turnCount = turnCount;
        this.config = config;
        this.players = this.config.getPlayers().values()
                .stream()
                .map(PlayerModel::getName).toArray(String[]::new);
        this.playerCount = players.length;
    }

    /**
     * checks if a piece will be moved or just be selected as current piece
     *
     * @param event
     */
    public void selectOrMovePiece(FieldSelectedEvent event) {
        if (isOwnedByCurrentPlayer(event)) {
            setSelectedField(event);
        } else if (selectedField != null) {
            if (selectedField == event.getField()) {
                selectedField = null;
                boardController.removeMovable();
            } else if (isAnotherPieceOwnedByPlayer(event)) {
                setSelectedField(event);
            } else if (!isValidField(event)) {
                selectedField = null;
                boardController.removeMovable();
            } else {
                movePiece(event);
            }
        }
    }

    /**
     * moves the selected piece to field designated by event
     *
     * @param event
     */
    private void movePiece(FieldSelectedEvent event) {
        ChessPieceModel piece = selectedField.getPiece().get();
        selectedField.removePiece();
        selectedField = null;
        event.getField().setPiece(piece);
        piece.hasMoved();
        boardController.removeMovable();
        turnCount++;
    }

    /**
     * Set a new selected Piece and updates boards with possible movement options
     *
     * @param event
     */
    private void setSelectedField(FieldSelectedEvent event) {
        boardController.removeMovable();
        if (event.getField().getPiece().isPresent()) {
            selectedField = event.getField();
            boardController.getChessField(event.getField().getColumn(), event.getField().getRow());
            PieceConfigModel pieceConfig = this.config.getPlayers().get(players[turnCount % playerCount]).getPieceConfig(event.getField().getPiece().get().getType());

            ObservableList<DirectionAndRangeProperty> movement = pieceConfig.getMovementProperties().directionsAndRangesProperty().get();
            ObservableList<DirectionAndRangeProperty> attacks = pieceConfig.getAttackProperties().directionsAndRangesProperty().get();

            int flipCoordinates = getCoordinateAdjustment();

            setMovableFields(selectedField, pieceConfig.getSkills().canIgnoreCollision(), flipCoordinates, movement);
            setAttacks(selectedField, attacks, flipCoordinates, pieceConfig.getSkills().canIgnoreCollision());

            if (selectedField.getPiece().isPresent() && !selectedField.getPiece().get().getHasMoved()) {
                ObservableList<DirectionAndRangeProperty> alternateFirstMove = pieceConfig.getAlternativeFirstMoves().getDirectionsAndRanges();
                setMovableFields(selectedField, pieceConfig.getSkills().canIgnoreCollision(), flipCoordinates, alternateFirstMove);
            }
        } else {
            selectedField = null;
        }
    }

    /**
     * return 1 if current player is on the bottom and -1 if he is on top
     *
     * @return 1 || -1
     */
    private int getCoordinateAdjustment() {
        int flipCoordinates = 1;

        if (turnCount % playerCount == 0) {
            flipCoordinates = -1;
        }
        return flipCoordinates;
    }

    /**
     * sets class Movable on all movable Fields defined by config for selected piece
     *
     * @param field            field where piece is standing
     * @param ignoresCollision if piece ignores collision with other pieces
     * @param flipCoordinates  from top or bottom
     * @param moves            list of moves to iterate
     */
    private void setMovableFields(ChessFieldControl field, boolean ignoresCollision, int flipCoordinates, ObservableList<DirectionAndRangeProperty> moves) {
        moves.forEach(entry -> {
            for (int i = entry.getRange().getMin(); i <= entry.getRange().getMax(); i++) {
                Optional<Node> f = boardController.getChessField(
                        field.getRow() + (entry.getDirection().getX() * i) * flipCoordinates,
                        field.getColumn() + (entry.getDirection().getY() * i) * flipCoordinates);

                if (f.isPresent() && !ignoresCollision && ((ChessFieldControl) f.get()).getPiece().isPresent()) {
                    i = entry.getRange().getMax() + 1;
                } else f.ifPresent(node -> node.getStyleClass().add("movable"));
            }
        });
    }

    /**
     * sets class attackable on all fields which could be attacked (and have a piece on it)
     *
     * @param field            field where piece is standing
     * @param ignoresCollision if piece ignores collision with other pieces
     * @param flipCoordinates  from top or bottom
     * @param attacks          list of moves to iterate
     */
    private void setAttacks(ChessFieldControl field, ObservableList<DirectionAndRangeProperty> attacks, int flipCoordinates, boolean ignoresCollision) {
        attacks.forEach(entry -> {
            for (int i = entry.getRange().getMin(); i <= entry.getRange().getMax(); i++) {
                Optional<Node> f = boardController.getChessField(
                        field.getRow() + (entry.getDirection().getX() * i) * flipCoordinates,
                        field.getColumn() + (entry.getDirection().getY() * i) * flipCoordinates);

                if (f.isPresent()) {
                    ChessPieceModel piece = ((ChessFieldControl) f.get()).getPiece().isPresent() ? ((ChessFieldControl) f.get()).getPiece().get() : null;
                    if (piece != null) {
                        if (piece.getPlayer() != selectedField.getPiece().get().getPlayer()) {
                            f.get().getStyleClass().add("attackable");
                            if (!ignoresCollision) {
                                i = entry.getRange().getMax() + 1;
                            }
                        } else {
                            i = entry.getRange().getMax() + 1;
                        }
                    }
                } else {
                    //out of bounds skip all following fields
                    i = entry.getRange().getMax() + 1;
                }
            }
        });
    }

    /**
     * checks if movable or attackable are in StyleClasses of field given by event
     *
     * @param event
     * @return true if any is set
     */
    private boolean isValidField(FieldSelectedEvent event) {
        return event.getField().getStyleClass().contains("movable") || event.getField().getStyleClass().contains("attackable");
    }


    /**
     * checks if player if differnt piece owned by current player was selected
     *
     * @param event
     * @return true if current player owns piece on field specified in event
     */
    private boolean isAnotherPieceOwnedByPlayer(FieldSelectedEvent event) {
        return selectedField.getPiece().isPresent() && event.getField().getPiece().isPresent() &&
                selectedField.getPiece().get().getPlayer() == event.getField().getPiece().get().getPlayer();
    }

    /**
     * checks if current player owns piece on field given by event
     *
     * @param event
     * @return true if current player owns piece on field specifiecd in event
     */
    private boolean isOwnedByCurrentPlayer(FieldSelectedEvent event) {
        if (event.getField().getPiece().isEmpty()) {
            return false;
        }
        return selectedField == null && PlayerColor.values()[turnCount % playerCount] == event.getField().getPiece().get().getPlayer();
    }

    /**
     * gets called by Board to bind view
     *
     * @param boardController
     */
    public void setBoard(ChessBoardControl boardController) {
        this.boardController = boardController;
    }
}
