package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.exceptions.IllegalPieceColorException;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessBoard;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessField;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
import ch.zhaw.pm3.checkmates.models.player.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.fail;

class GameSetupServiceTest {


    @Test
    public void createNewGameTest() {
        int id = GameSetupService.createNewGame();
        ChessGameLogic game = GameSetupService.getGame(id);
        ChessBoard chessBoard = new ChessBoard();
        try {
            PiecePositions pw = new PiecePositions("W");
            PiecePositions pb = new PiecePositions("B");
            PiecePositions[] positions = new PiecePositions[]{
                    pw, pb
            };
            chessBoard.createDefaultBoard(positions);
        } catch (IllegalPieceColorException e) {
            e.printStackTrace();
        }
        ChessField[][] defaultField = chessBoard.getFields();

        for (int i = 0; i < defaultField.length; i++) {
            for (int j = 0; j < defaultField[i].length; j++) {
                assertSame(defaultField[i][j].getFieldColor(), game.getChessField(i, j).getFieldColor());
                if (defaultField[i][j].getPiece() != null) {
                    if (game.getChessField(i, j).getPiece() != null) {
                        assertSame(defaultField[i][j].getPiece().getType(), game.getChessField(i, j).getPiece().getType());
                        assertSame(defaultField[i][j].getPiece().getPlayer(), game.getChessField(i, j).getPiece().getPlayer());
                    } else {
                        fail();
                    }
                }
            }
        }
    }
}