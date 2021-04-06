package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.GameConfigModel;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessBoardModel;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessFieldModel;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessPieceModel;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.properties.DirectionAndRangeProperty;
import ch.zhaw.pm3.checkmates.models.player.PlayerModel;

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
    private final GameConfigModel config;
    private ChessFieldModel selectedField;
    private ChessFieldModel[][] chessFields;
    private int turnCount = 0;


    //TODO Let Board handle setting classes on fields
    public ChessGameLogic(GameConfigModel config, ChessBoardModel chessBoardModel) {
        this.chessBoardSize = chessBoardModel.getSize();
        this.chessFields = chessBoardModel.getFields();
        this.config = config;
        this.players = this.config.getPlayers().values()
                .stream()
                .map(PlayerModel::getName).toArray(String[]::new);
        this.playerCount = players.length;
        this.chessFields = chessBoardModel.getFields();
        this.selectedField = null;
    }


    /**
     * moves the selected piece to field designated by event
     *
     * @param targetField represents the field on which the piece should be moved
     */
    public ChessPieceModel movePiece(ChessFieldModel targetField) {
        ChessPieceModel piece = null;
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
    public ChessFieldModel[][] getChessFields() {
        return chessFields;
    }

    /**
     * gets the last selectedField which was set over the getMovableFields Method
     *
     * @return ChessFieldModel
     */
    public ChessFieldModel getSelectedField() {
        return selectedField;
    }

    /**
     * gets the specified chess field by the given coordinates
     *
     * @param x int for the corresponding x axes on the chessboard
     * @param y int for the corresponding y axes on the chessboard
     * @return ChessFieldModel || null
     */
    public ChessFieldModel getChessField(int x, int y) {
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
    public List<ChessFieldModel> getMovableFields(ChessFieldModel selectedField) {
        this.selectedField = selectedField;
        List<DirectionAndRangeProperty> moves = getPieceConfiguration(selectedField).getMovementProperties().getDirectionsAndRanges();
        return getAvailableFields(selectedField, moves);
    }


    /**
     * sets class Movable on all movable Fields defined by config for selected piece but only if the piece has not moved yet
     *
     * @param selectedField    field where piece is standing
     * @return List<ChessFieldModel>
     */
    public List<ChessFieldModel> getMovableFieldsAlternativeFirstMove(ChessFieldModel selectedField) {
        List<DirectionAndRangeProperty> moves = getPieceConfiguration(selectedField).getAlternativeFirstMoves().getDirectionsAndRanges();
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
    public List<ChessFieldModel> getAttackableFields(ChessFieldModel selectedField) {
        List<DirectionAndRangeProperty> attacks = getPieceConfiguration(selectedField).getAttackProperties().getDirectionsAndRanges();
        List<ChessFieldModel> chessFieldModels = new LinkedList<>();
        if(!isPieceOwnedByCurrentPlayer(selectedField))
            return chessFieldModels;
        boolean ignoresCollision = selectedField.getPiece().ignoresCollision();
        for (DirectionAndRangeProperty vector : attacks) {
            for (int i = vector.getRange().getMin(); i <= vector.getRange().getMax(); i++) {
                int x = selectedField.getColumn() + vector.getDirection().getX() * i;
                int y = selectedField.getRow() + vector.getDirection().getY() * getCoordinateAdjustment() * i;
                if (validateCoordinates(x, y)) {
                    ChessFieldModel field = chessFields[x][y];
                    ChessPieceModel piece = field.getPiece();
                    if (piece != null) {
                        if (piece.getPlayer() != getPlayerColorByTurn()) {
                            chessFieldModels.add(field);
                            if (!ignoresCollision) {
                                break;
                            }
                        }
                    }
                }
            }
        };
        return chessFieldModels;
    }

    /**
     * gets the available fields
     *
     * @param selectedField    represents the field on which the piece is currently standing
     * @param moves            represents the movement vectors of a piece
     * @return List<ChessFieldModel>
     */
    private List<ChessFieldModel> getAvailableFields(ChessFieldModel selectedField, List<DirectionAndRangeProperty> moves) {
        List<ChessFieldModel> chessFieldModels = new LinkedList<>();
        if(!isPieceOwnedByCurrentPlayer(selectedField))
            return chessFieldModels;
        boolean ignoresCollision = selectedField.getPiece().ignoresCollision();
        for (DirectionAndRangeProperty vector : moves) {
            for (int i = vector.getRange().getMin(); i <= vector.getRange().getMax(); i++) {
                int x = selectedField.getColumn() + vector.getDirection().getX() * i;
                int y = selectedField.getRow() + vector.getDirection().getY() * getCoordinateAdjustment() * i;
                if (validateCoordinates(x, y)) {
                    ChessFieldModel field = chessFields[x][y];
                    if (!ignoresCollision && field.hasPiece()) {
                        break;
                    } else {
                        chessFieldModels.add(field);
                    }
                }
            }
        }
        return chessFieldModels;
    }

    /**
     * checks if current player owns piece on field given by event
     *
     * @param chessFieldModel the given field to check
     * @return true if current player owns piece on field specified in event
     */
    private boolean isPieceOwnedByCurrentPlayer(ChessFieldModel chessFieldModel) {
        return chessFieldModel.hasPiece() && getPlayerColorByTurn() == chessFieldModel.getPiece().getPlayer();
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
     * @param chessFieldModel the given field to check
     * @return true if current player owns piece on field specified in event
     */
    private boolean isPieceOwnedByAnotherPlayer(ChessFieldModel chessFieldModel) {
        return chessFieldModel.hasPiece() &&
                getPlayerColorByTurn() != chessFieldModel.getPiece().getPlayer();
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
     * @param chessFieldModel the given chessField
     * @return PieceConfigModel the specified configuration
     */
    private PieceConfigModel getPieceConfiguration(ChessFieldModel chessFieldModel) {
        return this.config.getPlayers().get(players[turnCount % playerCount]).getPieceConfig(chessFieldModel.getPiece().getType());
    }
}
