package ch.zhaw.pm3.checkmates.fxcontrollers.controls;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.exceptions.ChessFieldNodeIndexOutOfBoundException;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessField;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessPiece;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
import ch.zhaw.pm3.checkmates.models.player.Player;
import ch.zhaw.pm3.checkmates.services.ChessGameLogic;
import ch.zhaw.pm3.checkmates.services.GameSetupService;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.stage.Popup;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 * Controller for ChessBoard View
 *
 * @author nitscman
 */
public class ChessBoardControl extends GridPane {
    private final ChessGameLogic chessGameLogic;
    private final Double size = 800.0;
    private final ChessFieldControl[] chessFieldsPane;
    private static final Logger LOGGER = Logger.getLogger(ChessBoardControl.class.getName());

    /**
     * init a ChessBoardUiComponent manually
     * when done call displayComponent on your component
     */
    public ChessBoardControl() throws IOException {
        int gameId = GameSetupService.createNewGame();
        chessGameLogic = GameSetupService.getGame(gameId);
        chessFieldsPane = new ChessFieldControl[chessGameLogic.getChessBoardSize() * chessGameLogic.getChessBoardSize()];
        ViewLoader.load(this, ViewType.ChessBoard);
        initialize();
    }

    /**
     * init a ChessBoardUiComponent with non default setup
     * when done call displayComponent on your component
     */
    public ChessBoardControl(GameConfig config, String[] players, PiecePositions[] positions) throws IOException {
        int gameId = GameSetupService.createGame(config, players, positions);

        chessGameLogic = GameSetupService.getGame(gameId);

        chessFieldsPane = new ChessFieldControl[chessGameLogic.getChessBoardSize() * chessGameLogic.getChessBoardSize()];
        ViewLoader.load(this, ViewType.ChessBoard);
        initialize();
    }

    public ChessGameLogic getChessGameLogic() {
        return chessGameLogic;
    }

    /**
     * removes the piece from the field
     *
     * @param chessFieldPane the new piece
     */
    public void removePieceFromUI(ChessFieldControl chessFieldPane) {
        ChessPiece piece = getChessPieceFromNode(chessFieldPane);
        chessFieldPane.setSVG("");
        chessFieldPane.removeSvgCssClass(piece.getPlayer().getColor());
    }

    /**
     * removes the piece from the field
     *
     * @param chessFieldPane the new piece
     */
    public void removeAttackedPieceFromUI(ChessFieldControl chessFieldPane) {
        ChessField chessField = getChessFieldFromNode(chessFieldPane);
        if (chessField.hasPiece()) {
            chessFieldPane.setSVG("");
            chessFieldPane.removeSvgCssClass(chessField.getPiece().getPlayer().getColor());
        }
    }

    private void initialize() throws IOException {
        this.getStyleClass().add("chess-board");
        this.setPrefSize(size, size);
        double chessBoardSize = chessGameLogic.getChessBoardSize();
        for (int i = 0; i < chessGameLogic.getChessBoardSize(); i++) {
            for (int j = 0; j < chessGameLogic.getChessBoardSize(); j++) {
                ChessFieldControl chessFieldPane = new ChessFieldControl(size / chessBoardSize, size / chessBoardSize);
                chessFieldPane.getStyleClass().add("chess-field");
                ChessField chessField = chessGameLogic.getChessField(i, j);

                chessFieldPane.setBackground(new Background(new BackgroundFill(chessField.getFieldColor().getColor(), CornerRadii.EMPTY, Insets.EMPTY)));

                chessFieldPane.addEventFilter(MouseEvent.MOUSE_CLICKED, event -> {
                    if (event.getButton() == MouseButton.PRIMARY) {
                        Node node = (Node) event.getTarget();
                        while (!(node instanceof ChessFieldControl))
                            node = node.getParent();
                        ChessField chessFieldFromEvent = getChessFieldFromNode(node);
                        if (chessFieldPane.getStyleClass().contains("movable") || chessFieldPane.getStyleClass().contains("attackable")) {
                            movePiece(chessFieldFromEvent, (ChessFieldControl) node);
                        } else {
                            setAvailableFields(chessFieldFromEvent);
                        }
                    }
                });
                chessFieldsPane[get2DIndexTo1D(i, j)] = chessFieldPane;

                if (chessField.hasPiece()) {
                    chessFieldPane.setSVG(chessField.getSVGPath());
                    chessFieldPane.addSvgCssClass(chessField.getPiece().getPlayer().getColor());
                }
                this.add(chessFieldPane, i, j);
            }
            createSideLetter(97 + i, i, (int) chessBoardSize - 1);
            createSideNumber(0, i);
        }
    }

    private ChessFieldControl getChessFieldControlByRowColumnIndex(int column, int row) throws ChessFieldNodeIndexOutOfBoundException {
        return chessFieldsPane[get2DIndexTo1D(column, row)];
    }

    private void createSideLetter(int character, int col, int row) {
        Label l = new Label();
        l.getStyleClass().add("side-label");
        l.getStyleClass().add("letter");
        l.setText(Character.toString((char) character));
        l.setAlignment(Pos.TOP_RIGHT);
        this.add(l, col, row);
        GridPane.setHalignment(l, HPos.RIGHT);
        GridPane.setValignment(l, VPos.BOTTOM);
    }

    private void createSideNumber(int col, int row) {
        Label l = new Label();
        l.getStyleClass().add("side-label");
        l.getStyleClass().add("number");
        l.setText(Integer.toString(8 - row));
        this.add(l, col, row);
        GridPane.setHalignment(l, HPos.LEFT);
        GridPane.setValignment(l, VPos.BOTTOM);
    }

    private int get2DIndexTo1D(int column, int row) {
        return column * getChessGameLogic().getChessBoardSize() + row;
    }

    private void movePiece(ChessField moveToField, ChessFieldControl targetChessFieldControl) {
        try {
            ChessGameLogic chessGameLogic = getChessGameLogic();
            ChessField chessField = chessGameLogic.getSelectedField();
            ChessFieldControl chessFieldPane = getChessFieldControlByRowColumnIndex(chessField.getColumn(), chessField.getRow());
            removePieceFromUI(chessFieldPane);
            removeAttackedPieceFromUI(targetChessFieldControl);
            ChessPiece chessPiece = chessGameLogic.movePiece(moveToField);
            setPieceToUI(chessPiece, targetChessFieldControl);
            removeMovable();
            if (chessPiece.getType() == PieceType.PAWN/*chessPiece.getSkills().isPromotable()*/ && chessGameLogic.checkIfPromote(moveToField, chessPiece)) {
                LOGGER.log(Level.INFO, "promoting piece...");
                showPromotionDialog(chessPiece, targetChessFieldControl);
            }
        } catch (ChessFieldNodeIndexOutOfBoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Shows the promotion dialog and disables the Chessboard
     *
     * @param chessPiece        chess piece to promote
     * @param chessFieldControl location of the piece
     */
    private void showPromotionDialog(ChessPiece chessPiece, ChessFieldControl chessFieldControl) {
        this.setDisable(true);
        LOGGER.log(Level.INFO, "disabled ChessBoardControl GridPane");
        Popup promotePopup = generatePromotionDialog(chessPiece, chessFieldControl, chessGameLogic.getPlayersfromGameConfig());
        LOGGER.log(Level.INFO, "generated promotion dialog");
        promotePopup.show(this.getScene().getWindow());
    }

    /**
     * generates the content of the promotion dialog
     *
     * @param chessPiece        chess piece to promote
     * @param chessFieldControl location of the piece
     * @param players           list of players playing the game
     * @return a Popup JavaFX Node
     */
    private Popup generatePromotionDialog(ChessPiece chessPiece, ChessFieldControl chessFieldControl, Map<String, Player> players) {
        Popup promotePopup = new Popup();
        GridPane popupContent = new GridPane();
        Label promoteLabel = new Label("promote to");
        popupContent.add(promoteLabel, 0, 0);

        players.forEach((name, player) -> {
            if (player.getColorFromStartPosition() == chessPiece.getPlayer()) {
                AtomicInteger pieceTypeCounter = new AtomicInteger();
                pieceTypeCounter.set(0);
                player.getPieceConfigs().forEach((pieceType, pieceConfigModel) -> {
                    if (!pieceConfigModel.getSkills().isPromotable() && pieceType != PieceType.KING) {
                        Button currentButton = generatePromoteButton(pieceType);
                        currentButton.setOnAction(generatePromoteButtonAction(chessPiece, chessFieldControl, promotePopup, pieceConfigModel));
                        popupContent.add(currentButton, 0, pieceTypeCounter.incrementAndGet());
                    }
                });
                LOGGER.log(Level.INFO, String.format("%d different Options to promote found", pieceTypeCounter.get()));
            }
        });
        promotePopup.getContent().add(popupContent);
        return promotePopup;
    }

    /**
     * Generate the buttons of the promotion dialog
     *
     * @param pieceType type the button corresponds with
     * @return a Button JavaFX Node
     */
    private Button generatePromoteButton(PieceType pieceType) {
        /*SVGPath svg = new SVGPath();
        svg.setContent(pieceType.getSVGPath()); If we want to use Pictures instead of text for buttons*/
        Button currentButton = new Button(pieceType.getImage());
        currentButton.setPrefSize(75, 25);
        return currentButton;
    }

    /**
     * Generates the event handler for the onklick event of the Button
     *
     * @param chessPiece        the chess piece to promote
     * @param chessFieldControl the location of the piece
     * @param promotePopup      required for closing
     * @param pieceConfigModel  the pieceConfigModel to which the piece will be promoted
     * @return the event handler
     */
    private EventHandler<ActionEvent> generatePromoteButtonAction(ChessPiece chessPiece, ChessFieldControl chessFieldControl, Popup promotePopup, PieceConfigModel pieceConfigModel) {
        EventHandler<ActionEvent> handler = event -> {
            promotePopup.hide();
            LOGGER.log(Level.INFO, "Popup hidden");
            this.setDisable(false);
            LOGGER.log(Level.INFO, "ChessBoardControl GridPane enabled");
            promoteChessPiece(chessPiece, pieceConfigModel, chessFieldControl);
            LOGGER.log(Level.INFO, String.format("%s promoted", chessPiece.getType().getImage()));
        };
        return handler;
    }

    /**
     * promotes the chess piece and refreshes the scene
     *
     * @param chessPiece        the chess piece to promote
     * @param pieceConfigModel  the pieceConfigModel to which the piece will be promoted
     * @param chessFieldControl the location of the piece
     */
    private void promoteChessPiece(ChessPiece chessPiece, PieceConfigModel pieceConfigModel, ChessFieldControl chessFieldControl) {
        chessPiece.setType(pieceConfigModel.getPieceType());
        LOGGER.log(Level.INFO, String.format("%s type set", chessPiece.getType().getImage()));
        chessPiece.setSkills(pieceConfigModel.getSkills());
        LOGGER.log(Level.INFO, String.format("%s skill set", chessPiece.getType().getImage()));
        removePieceFromUI(chessFieldControl);
        setPieceToUI(chessPiece, chessFieldControl);
        LOGGER.log(Level.INFO, String.format("%s refreshed on UI", chessPiece.getType().getImage()));
    }

    private void setAvailableFields(ChessField srcField) {
        removeMovable();
        if (srcField.hasPiece()) {
            ChessGameLogic chessGameLogic = getChessGameLogic();
            List<ChessField> movableChessFields = chessGameLogic.getMovableFields(srcField);
            List<ChessField> attackableChessFields = chessGameLogic.getAttackableFields(srcField);
            movableChessFields.addAll(chessGameLogic.getMovableFieldsAlternativeFirstMove(srcField));
            try {
                for (ChessField chessField : movableChessFields) {
                    ChessFieldControl chessFieldControl = getChessFieldControlByRowColumnIndex(chessField.getColumn(), chessField.getRow());
                    chessFieldControl.getStyleClass().add("movable");
                }
                for (ChessField chessField : attackableChessFields) {
                    ChessFieldControl chessFieldControl = getChessFieldControlByRowColumnIndex(chessField.getColumn(), chessField.getRow());
                    chessFieldControl.getStyleClass().add("attackable");
                }
            } catch (ChessFieldNodeIndexOutOfBoundException e) {
                e.printStackTrace();
            }
        }
    }

    private void removeMovable() {
        for (ChessFieldControl chessFieldPane : chessFieldsPane) {
            chessFieldPane.getStyleClass().removeAll("movable");
            chessFieldPane.getStyleClass().removeAll("attackable");
        }
    }

    /**
     * removes if necessary and set new piece
     *
     * @param piece          the new piece
     * @param chessFieldPane the new piece
     */
    private void setPieceToUI(ChessPiece piece, ChessFieldControl chessFieldPane) {
        chessFieldPane.setSVG(piece.getType().getSVGPath());
        chessFieldPane.addSvgCssClass(piece.getPlayer().getColor());
    }

    private ChessPiece getChessPieceFromNode(Node pane) {
        return chessGameLogic.getChessField(GridPane.getColumnIndex(pane), GridPane.getRowIndex(pane)).getPiece();
    }

    private ChessField getChessFieldFromNode(Node pane) {
        return chessGameLogic.getChessField(GridPane.getColumnIndex(pane), GridPane.getRowIndex(pane));
    }
}
