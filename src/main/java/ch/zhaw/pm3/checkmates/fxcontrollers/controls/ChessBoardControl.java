package ch.zhaw.pm3.checkmates.fxcontrollers.controls;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.exceptions.ChessFieldNodeIndexOutOfBoundException;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessField;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessPiece;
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
import javafx.scene.layout.*;
import javafx.scene.shape.SVGPath;
import javafx.stage.Popup;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;


/**
 * Controller for ChessBoard View
 *
 * @author nitscman
 */
public class ChessBoardControl extends GridPane {
    private final ChessGameLogic chessGameLogic;
    private final Double size = 800.0;
    private final ChessFieldControl[] chessFieldsPane;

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
                ChessFieldControl chessFieldPane = new ChessFieldControl(size / chessBoardSize,size / chessBoardSize);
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
            createSideLetter(97 + i, i, (int)chessBoardSize - 1);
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
            if(chessPiece.getType()== PieceType.PAWN/*chessPiece.getSkills().isPromotable()*/ && chessGameLogic.checkIfPromote(moveToField, chessPiece)){
                promotePiece(chessPiece,targetChessFieldControl);
            }
        } catch (ChessFieldNodeIndexOutOfBoundException e) {
            e.printStackTrace();
        }
    }

    private void promotePiece(ChessPiece chessPiece, ChessFieldControl chessFieldControl) {
        Popup promotePopup = new Popup();
        getPromotePopupContent(chessPiece,promotePopup, chessFieldControl);
        promotePopup.show(this.getScene().getWindow());
        //todo UIII & Promote
    }

    private void getPromotePopupContent(ChessPiece chessPiece, Popup promotePopup, ChessFieldControl chessFieldControl) {
        GridPane popupContent = new GridPane();
        Label promoteLabel = new Label("promote to");
        popupContent.add(promoteLabel,0,0);
        GameConfig gameConfig = chessGameLogic.getConfig();
        gameConfig.getPlayers().forEach((name, player)-> {
            if(player.getColorFromStartPosition() == chessPiece.getPlayer()){
                AtomicInteger pieceTypeCounter = new AtomicInteger();
                pieceTypeCounter.set(0);
                player.getPieceConfigs().forEach((pieceType, pieceConfigModel) -> {
                    popupContent.add(generatePromoteButton(chessPiece, chessPiece,player, chessFieldControl,promotePopup,pieceType),0,pieceTypeCounter.incrementAndGet());
                });
            }
        });
        promotePopup.getContent().add(popupContent);
    }

    private Node generatePromoteButton(ChessPiece chessPiece, ChessPiece chessPiece1, Player player, ChessFieldControl chessFieldControl, Popup promotePopup,PieceType pieceType) {
                    /*SVGPath svg = new SVGPath();
                    svg.setContent(pieceType.getSVGPath()); -> If we want to use Pictures instead of text for buttons*/
        Button currentButton = new Button(pieceType.getImage());
        currentButton.setPrefSize(75,25);
        currentButton.setOnAction(generatePromoteButtonAction(chessPiece,currentButton,player,chessFieldControl, promotePopup));
        return currentButton;
    }

    private EventHandler<ActionEvent> generatePromoteButtonAction(ChessPiece chessPiece, Button currentButton, Player player, ChessFieldControl chessFieldControl, Popup promotePopup) {
        EventHandler<ActionEvent> handler = event -> {
            promotePopup.hide();
            promoteChessPiece(chessPiece, currentButton.getText(), player, chessFieldControl);
        };
        return handler;
    }

    private void promoteChessPiece(ChessPiece chessPiece, String text, Player player, ChessFieldControl chessFieldControl){
        chessPiece.setType(PieceType.valueOf(text.toUpperCase(Locale.ROOT)));
        chessPiece.setSkills(player.getPieceConfig(PieceType.valueOf(text.toUpperCase(Locale.ROOT))).getSkills());
        setPieceToUI(chessPiece, chessFieldControl);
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
