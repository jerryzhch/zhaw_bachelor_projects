package ch.zhaw.pm3.checkmates.mvc.models;

import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.mvc.controllers.controls.events.FieldSelectedEvent;
import javafx.event.EventHandler;

public class ChessGameLogicHandler implements EventHandler<FieldSelectedEvent> {
    // TODO replace sout with Logger
    private final ChessGameLogic gameLogic;
    private boolean initialized = false;

    public ChessGameLogicHandler(ChessGameLogic gameLogic) {
        super();
        this.gameLogic = gameLogic;
    }

    @Override
    public void handle(FieldSelectedEvent event) {
        if (initialized) {
            gameLogic.selectOrMovePiece(event);
        } else {
            System.out.println("not initialized correctly");
        }
    }

    /**
     * finalizes initalization of EventHandler
     *
     * @param board the boards which needs the logic
     */
    public void setBoard(ChessBoardControl board) {
        initialized = true;
        this.gameLogic.setBoard(board);
    }
}
