package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.enums.FieldColor;
import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.exceptions.UnequalBoardsException;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessBoard;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessField;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessPiece;
import ch.zhaw.pm3.checkmates.models.chessboard.PiecePlacement;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
import ch.zhaw.pm3.checkmates.models.piece.properties.DirectionAndRange;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;
import ch.zhaw.pm3.checkmates.models.player.Player;
import ch.zhaw.pm3.checkmates.utils.NotationToPiece;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 * Handles GameLogic of a ChessGame
 *
 * @author acharsaf
 */
public class ChessGameLogic {
    private static final Logger LOGGER = Logger.getLogger(ChessGameLogic.class.getName());
    private final int chessBoardSize;
    private final int playerCount;
    private final String[] players;
    private final GameConfig config;
    private ChessField selectedField;
    private ChessField[][] chessFields;
    private int turnCount = 0;

    /**
     * Public Constructor
     *
     * @param config     config
     * @param chessBoard board
     */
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
        PiecePositions[] positions = config.getPlayers().values().stream().map(Player::getStartingPositions).toArray(PiecePositions[]::new);
        preparePlayers(config, positions);
    }

    /**
     * Public Constructor
     *
     * @param config     config
     * @param players    players
     * @param chessBoard board
     */
    public ChessGameLogic(GameConfig config, String[] players, ChessBoard chessBoard) {
        this.chessBoardSize = chessBoard.getSize();
        this.chessFields = chessBoard.getFields();
        this.config = config;
        this.players = players;
        this.playerCount = players.length;
        this.chessFields = chessBoard.getFields();
        this.selectedField = null;
        preparePlayers(config, new PiecePositions[]{config.getPlayers().get(players[0]).getStartingPositions(), config.getPlayers().get(players[1]).getStartingPositions()});
    }

    /**
     * moves the selected piece to field designated by event
     *
     * @param targetField represents the field on which the piece should be moved
     */
    public ChessPiece movePiece(ChessField targetField) {
        ChessPiece piece = null;
        if (selectedField.hasPiece()) {
            piece = selectedField.getPiece();
            selectedField.removePiece();
            targetField.setPiece(piece);
            piece.setHasMoved();
            turnCount++;
            selectedField = null;
        }
        return piece;
    }

    public GameConfig getConfig() {
        return config;
    }

    public Map<String, Player> getPlayersfromGameConfig() {
        return config.getPlayers();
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
     * sets class Movable on all movable Fields defined by config for selected piece
     *
     * @param selectedField field where piece is standing
     * @return List<ChessFieldModel>
     */
    public List<ChessField> getMovableFields(ChessField selectedField) {
        this.selectedField = selectedField;
        List<DirectionAndRange> moves = getPieceConfiguration(selectedField).getMovementProperties();
        return getAvailableFields(selectedField, moves);
    }


    /**
     * sets class Movable on all movable Fields defined by config for selected piece but only if the piece has not moved yet
     *
     * @param selectedField field where piece is standing
     * @return List<ChessFieldModel>
     */
    public List<ChessField> getMovableFieldsAlternativeFirstMove(ChessField selectedField) {
        List<DirectionAndRange> moves = getPieceConfiguration(selectedField).getAlternativeFirstMoves();
        if (selectedField.getPiece().hasMoved()) {
            return new LinkedList<>();
        }
        return getAvailableFields(selectedField, moves);
    }

    /**
     * sets class Attackable on all fields which could be attacked (and have a piece on it)
     *
     * @param selectedField field where piece is standing
     * @return List<ChessFieldModel>
     */
    public List<ChessField> getAttackableFields(ChessField selectedField) {
        List<DirectionAndRange> attacks = getPieceConfiguration(selectedField).getAttackProperties();
        List<ChessField> chessFields = new LinkedList<>();
        if (!isPieceOwnedByCurrentPlayer(selectedField))
            return chessFields;
        boolean ignoresCollision = selectedField.getPiece().ignoresCollision();
        for (DirectionAndRange vector : attacks) {
            for (int i = vector.getRange().getMin(); i <= vector.getRange().getMax(); i++) {
                int x = selectedField.getColumn() + vector.getDirection().getX() * i;
                int y = selectedField.getRow() + vector.getDirection().getY() * getCoordinateAdjustment() * i;
                if (validateCoordinates(x, y)) {
                    ChessField field = getChessField(x, y);
                    if (isPieceOwnedByCurrentPlayer(field) && !ignoresCollision) {
                        break;
                    }
                    if (field.hasPiece()) {
                        chessFields.add(field);
                        break;
                    }
                    if (field.hasPiece() && !isPieceOwnedByCurrentPlayer(field)) {
                        chessFields.add(field);
                    }
                }
            }
        }
        return chessFields;
    }

    /**
     * checks whether a chess piece can be promoted
     *
     * @param currentField the current location of the piece
     * @param piece        the piece to check
     * @return true if promotable is set in Skill
     */
    public boolean checkIfPromote(ChessField currentField, ChessPiece piece) {
        PlayerColor pieceColor = piece.getPlayer();
        if ((pieceColor == PlayerColor.BLACK && currentField.getRow() == chessBoardSize - 1) ||
                (pieceColor == PlayerColor.WHITE && currentField.getRow() == 0)) {
            LOGGER.log(Level.INFO, String.format("promote %s", piece.getType().getImage()));
            return true;
        }
        return false;
    }

    /**
     * Generates the chessField with the corresponding piece on it (including the piece skills). Public for tests
     *
     * @param placement PiecePositions
     * @param col       column of field
     * @param row       row of field
     * @param config    config
     * @return new Field
     */
    public ChessField generateField(PiecePlacement placement, int col, int row, GameConfig config) {
        FieldColor fieldColor = (col + row) % 2 == 1 ? FieldColor.BLACK : FieldColor.WHITE;
        ChessField field = new ChessField(fieldColor, col, row);
        String pieceString = placement.getPiece(col, row);
        PlayerColor playerColor;
        if (pieceString != null && !pieceString.isEmpty()) {
            Skill skills;
            if (row <= 3) {
                skills = getSkillsFromConfig(config, pieceString, players[0]);
                playerColor = PlayerColor.BLACK;
            } else {
                skills = getSkillsFromConfig(config, pieceString, players[1]);
                playerColor = PlayerColor.WHITE;
            }
            field.setPiece(NotationToPiece.createPieceFromNotation(pieceString, skills, playerColor));
        }
        return field;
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
     * gets the available fields
     *
     * @param selectedField represents the field on which the piece is currently standing
     * @param moves         represents the movement vectors of a piece
     * @return List<ChessFieldModel>
     */
    private List<ChessField> getAvailableFields(ChessField selectedField, List<DirectionAndRange> moves) {
        List<ChessField> chessFields = new LinkedList<>();
        if (!isPieceOwnedByCurrentPlayer(selectedField))
            return chessFields;
        boolean ignoresCollision = selectedField.getPiece().ignoresCollision();
        for (DirectionAndRange vector : moves) {
            for (int i = vector.getRange().getMin(); i <= vector.getRange().getMax(); i++) {
                int x = selectedField.getColumn() + vector.getDirection().getX() * i;
                int y = selectedField.getRow() + vector.getDirection().getY() * getCoordinateAdjustment() * i;
                if (validateCoordinates(x, y)) {
                    ChessField field = getChessField(x, y);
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
     * @param chessField the given chessField
     * @return PieceConfigModel the specified configuration
     */
    private PieceConfigModel getPieceConfiguration(ChessField chessField) {
        return this.config.getPlayers().get(players[turnCount % playerCount]).getPieceConfig(chessField.getPiece().getType());
    }

    /**
     * prepares the piece placement of the corresponding players
     *
     * @param config config
     */
    private void preparePlayers(GameConfig config, PiecePositions[] positions) {
        PiecePlacement placement = null;
        try {
            positions[0].setColor(PlayerColor.WHITE);
            positions[1].setColor(PlayerColor.BLACK);
            placement = new PiecePlacement(positions[1].getPiecePositions(), positions[0].getPiecePositions());
        } catch (UnequalBoardsException e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
        }
        for (int i = 0; i < chessBoardSize; i++) {
            for (int j = 0; j < chessBoardSize; j++) {
                assert placement != null;
                chessFields[i][j] = generateField(placement, i, j, config);
            }
        }
    }

    /**
     * gets the corresponding skills of a piece (ignores collision, is promotable,..)
     *
     * @param config      config
     * @param pieceString Shorthand Notation of Piece
     * @param playerName  Name of Player
     * @return Skill defined in Player Config
     */
    private Skill getSkillsFromConfig(GameConfig config, String pieceString, String playerName) {
        Map<PieceType, PieceConfigModel> pieces = config.getPlayers().get(playerName).getPieceConfigs();
        PieceConfigModel piece;
        switch (pieceString.toLowerCase().charAt(0)) {
            case 'p':
                piece = pieces.get(PieceType.PAWN);
                break;
            case 'k':
                piece = pieces.get(PieceType.KING);
                break;
            case 'q':
                piece = pieces.get(PieceType.QUEEN);
                break;
            case 'r':
                piece = pieces.get(PieceType.ROOK);
                break;
            case 'b':
                piece = pieces.get(PieceType.BISHOP);
                break;
            case 'h':
                piece = pieces.get(PieceType.KNIGHT);
                break;
            default:
                throw new IllegalStateException("Unexpected value for PieceType: " + pieceString.charAt(0));
        }
        return piece.getSkills();
    }
}
