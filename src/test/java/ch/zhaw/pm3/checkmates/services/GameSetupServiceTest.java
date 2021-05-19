package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessBoard;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessField;
import ch.zhaw.pm3.checkmates.models.chessboard.PiecePlacement;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameSetupServiceTest {

    @Test
    void testCreateNewGame() {
        int id = GameSetupService.createNewGame();
        ChessGameLogic game = GameSetupService.getGame(id);
        ChessBoard chessBoard = new ChessBoard();

        ChessField[][] defaultField = chessBoard.getFields();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                defaultField[i][j] = game.generateField(new PiecePlacement(), i, j, new GameConfig());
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
        int id2 = GameSetupService.createGame(GameSetupService.getGame(id).getConfig(), GameSetupService.getGame(id).getConfig().getPlayers().keySet().toArray(new String[2]));
        assertEquals(GameSetupService.getGame(id2).getConfig().getConfigName(), GameSetupService.getGame(id).getConfig().getConfigName());
    }
}
