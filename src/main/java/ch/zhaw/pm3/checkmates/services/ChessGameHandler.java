package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.events.FieldSelectedEvent;
import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessBoardControl;
import javafx.event.EventHandler;


/**
 * EventHandler to be called when a ChessField is clicked
 *
 * @author nitscman
 */
public class ChessGameHandler implements EventHandler<FieldSelectedEvent> {
    // TODO replace sout with Logger
    private final ChessGameLogic gameLogic;
    private boolean initialized = false;

    public ChessGameHandler(ChessGameLogic gameLogic) {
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
