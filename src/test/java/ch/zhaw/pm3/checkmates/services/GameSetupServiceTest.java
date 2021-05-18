package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessBoard;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessField;
import ch.zhaw.pm3.checkmates.models.chessboard.PiecePlacement;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.fail;

class GameSetupServiceTest {

    //TODO Fix
    @Test
    public void createNewGameTest() {
        int id = GameSetupService.createNewGame();
        ChessGameLogic game = GameSetupService.getGame(id);
        ChessBoard chessBoard = new ChessBoard();

        ChessField[][] defaultField = chessBoard.getFields();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                defaultField[i][j] = game.generateField(new PiecePlacement(),i, j, new GameConfig());
            }
        }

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