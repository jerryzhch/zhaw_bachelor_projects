package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessBoard;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessField;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessPiece;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.properties.DirectionAndRange;
import ch.zhaw.pm3.checkmates.models.player.Player;

import java.util.LinkedList;
import java.util.List;


/**
 * Handles GameLogic of a ChessGame
 *
 * @author nitscman
 */
public class ChessGameLogic {
    private final int chessBoardSize;
    private final int playerCount;
    private final String[] players;
    private final GameConfig config;
    private ChessField selectedField;
    private ChessField[][] chessFields;
    private int turnCount = 0;


    //TODO Let Board handle setting classes on fields
    public ChessGameLogic(GameConfig config, ChessBoard chessBoard) {
        this.chessBoardSize = chessBoard.getSize();
        this.chessFields = chessBoard.getFields();
        this.config = config;
        this.players = this.config.getPlayers().values()
                .stream()
                .map(Player::getName).toArray(String[]::new);
        this.playerCount = players.length;
        this.chessFields = chessBoard.getFields();
        this.selectedField = null;
    }


    /**
     * moves the selected piece to field designated by event
     *
     * @param targetField represents the field on which the piece should be moved
     */
    public ChessPiece movePiece(ChessField targetField) {
        ChessPiece piece = null;
        if(selectedField.hasPiece()) {
            piece = selectedField.getPiece();
            selectedField.removePiece();
            targetField.setPiece(piece);
            piece.setHasMoved();
            turnCount++;
            selectedField = null;
        }
        return piece;
    }


    /**
     * gets the specified chessboard size for the current game
     *
     * @return int
     */
    public int getChessBoardSize() {
        return chessBoardSize;
    }

    /**
     * gets all the chessFields in the current game
     *
     * @return ChessFieldModel[][]
     */
    public ChessField[][] getChessFields() {
        return chessFields;
    }

    /**
     * gets the last selectedField which was set over the getMovableFields Method
     *
     * @return ChessFieldModel
     */
    public ChessField getSelectedField() {
        return selectedField;
    }

    /**
     * gets the specified chess field by the given coordinates
     *
     * @param x int for the corresponding x axes on the chessboard
     * @param y int for the corresponding y axes on the chessboard
     * @return ChessFieldModel || null
     */
    public ChessField getChessField(int x, int y) {
        if (validateCoordinates(x, y)) {
            return chessFields[x][y];
        }
        return null;
    }

    /**
     * return 1 if current player is on the bottom and -1 if he is on top
     *
     * @return 1 || -1
     */
    private int getCoordinateAdjustment() {
        return turnCount % playerCount == 0 ? -1 : 1;
    }

    /**
     * sets class Movable on all movable Fields defined by config for selected piece
     *
     * @param selectedField    field where piece is standing
     * @return List<ChessFieldModel>
     */
    public List<ChessField> getMovableFields(ChessField selectedField) {
        this.selectedField = selectedField;
        List<DirectionAndRange> moves = getPieceConfiguration(selectedField).getMovementProperties().getDirectionsAndRanges();
        return getAvailableFields(selectedField, moves);
    }


    /**
     * sets class Movable on all movable Fields defined by config for selected piece but only if the piece has not moved yet
     *
     * @param selectedField    field where piece is standing
     * @return List<ChessFieldModel>
     */
    public List<ChessField> getMovableFieldsAlternativeFirstMove(ChessField selectedField) {
        List<DirectionAndRange> moves = getPieceConfiguration(selectedField).getAlternativeFirstMoves().getDirectionsAndRanges();
        if (selectedField.getPiece().hasMoved()) {
            return new LinkedList<>();
        }
        return getAvailableFields(selectedField, moves);
    }

    /**
     * sets class Attackable on all fields which could be attacked (and have a piece on it)
     *
     * @param selectedField    field where piece is standing
     * @return List<ChessFieldModel>
     */
    public List<ChessField> getAttackableFields(ChessField selectedField) {
        List<DirectionAndRange> attacks = getPieceConfiguration(selectedField).getAttackProperties().getDirectionsAndRanges();
        List<ChessField> chessFields = new LinkedList<>();
        if(!isPieceOwnedByCurrentPlayer(selectedField))
            return chessFields;
        boolean ignoresCollision = selectedField.getPiece().ignoresCollision();
        for (DirectionAndRange vector : attacks) {
            for (int i = vector.getRange().getMin(); i <= vector.getRange().getMax(); i++) {
                int x = selectedField.getColumn() + vector.getDirection().getX() * i;
                int y = selectedField.getRow() + vector.getDirection().getY() * getCoordinateAdjustment() * i;
                if (validateCoordinates(x, y)) {
                    ChessField field = this.chessFields[x][y];
                    ChessPiece piece = field.getPiece();
                    if (piece != null) {
                        if (piece.getPlayer() != getPlayerColorByTurn()) {
                            chessFields.add(field);
                            if (!ignoresCollision) {
                                break;
                            }
                        }
                    }
                }
            }
        };
        return chessFields;
    }

    /**
     * gets the available fields
     *
     * @param selectedField    represents the field on which the piece is currently standing
     * @param moves            represents the movement vectors of a piece
     * @return List<ChessFieldModel>
     */
    private List<ChessField> getAvailableFields(ChessField selectedField, List<DirectionAndRange> moves) {
        List<ChessField> chessFields = new LinkedList<>();
        if(!isPieceOwnedByCurrentPlayer(selectedField))
            return chessFields;
        boolean ignoresCollision = selectedField.getPiece().ignoresCollision();
        for (DirectionAndRange vector : moves) {
            for (int i = vector.getRange().getMin(); i <= vector.getRange().getMax(); i++) {
                int x = selectedField.getColumn() + vector.getDirection().getX() * i;
                int y = selectedField.getRow() + vector.getDirection().getY() * getCoordinateAdjustment() * i;
                if (validateCoordinates(x, y)) {
                    ChessField field = this.chessFields[x][y];
                    if (!ignoresCollision && field.hasPiece()) {
                        break;
                    } else {
                        chessFields.add(field);
                    }
                }
            }
        }
        return chessFields;
    }

    /**
     * checks if current player owns piece on field given by event
     *
     * @param chessField the given field to check
     * @return true if current player owns piece on field specified in event
     */
    private boolean isPieceOwnedByCurrentPlayer(ChessField chessField) {
        return chessField.hasPiece() && getPlayerColorByTurn() == chessField.getPiece().getPlayer();
    }

    /**
     * @return the current color of the current player turn
     */
    private PlayerColor getPlayerColorByTurn() {
        return PlayerColor.values()[turnCount % playerCount];
    }

    /**
     * checks if player if different piece owned by current player was selected
     *
     * @param chessField the given field to check
     * @return true if current player owns piece on field specified in event
     */
    private boolean isPieceOwnedByAnotherPlayer(ChessField chessField) {
        return chessField.hasPiece() &&
                getPlayerColorByTurn() != chessField.getPiece().getPlayer();
    }

    /**
     * Validates if the given coordinates are in the specified fields range
     *
     * @param x represents the x axes of the specified int
     * @param y represents the y axes of the specified int
     * @return true if coordinates are valid
     */
    private boolean validateCoordinates(int x, int y) {
        return x < chessBoardSize && y < chessBoardSize && x >= 0 && y >= 0;
    }


    /**
     *
     * @param chessField the given chessField
     * @return PieceConfigModel the specified configuration
     */
    private PieceConfigModel getPieceConfiguration(ChessField chessField) {
        return this.config.getPlayers().get(players[turnCount % playerCount]).getPieceConfig(chessField.getPiece().getType());
    }
}
