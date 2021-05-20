package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.enums.FieldColor;
import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.fail;

class GameSetupServiceTest {

    //TODO Fix
    @Test
    public void createNewGameTest() {
        int id = GameSetupService.createNewGame();
        ChessGameLogic game = GameSetupService.getGame(id);

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                assertSame((i + j) % 2 == 1 ? FieldColor.BLACK : FieldColor.WHITE, game.getChessField(i, j).getFieldColor());
                if (j == 1 || j == 6) {
                    assertSame(PieceType.PAWN, game.getChessField(i, j).getPiece().getType());
                } else if (j == 0 || j == 7) {
                    switch (i) {
                        case 0:
                        case 7:
                            assertSame(PieceType.ROOK, game.getChessField(i, j).getPiece().getType());
                            break;
                        case 1:
                        case 6:
                            assertSame(PieceType.KNIGHT, game.getChessField(i, j).getPiece().getType());
                            break;
                        case 2:
                        case 5:
                            assertSame(PieceType.BISHOP, game.getChessField(i, j).getPiece().getType());
                            break;
                        case 3:
                            assertSame(PieceType.QUEEN, game.getChessField(i, j).getPiece().getType());
                            break;
                        case 4:
                            assertSame(PieceType.KING, game.getChessField(i, j).getPiece().getType());
                            break;
                        default:
                            fail();
                    }
                }
                if (j == 0 || j == 1) {
                    assertSame(PlayerColor.BLACK, game.getChessField(i, j).getPiece().getPlayer());
                } else if (j == 6 || j == 7) {
                    assertSame(PlayerColor.WHITE, game.getChessField(i, j).getPiece().getPlayer());
                }
            }
        }
    }

}
