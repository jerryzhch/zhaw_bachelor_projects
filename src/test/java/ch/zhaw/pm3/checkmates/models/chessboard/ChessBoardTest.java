package ch.zhaw.pm3.checkmates.models.chessboard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ChessBoardTest {
    private ChessBoard board;

    @BeforeEach
    void setUp() {
        board = new ChessBoard();
    }

    @Test
    void testGetFields() {
        assertEquals(board.getFields().length, 8);
        assertEquals(board.getFields()[0].length, 8);
    }

    @Test
    void testGetSize() {
        assertEquals(board.getSize(), 8);
    }
}
