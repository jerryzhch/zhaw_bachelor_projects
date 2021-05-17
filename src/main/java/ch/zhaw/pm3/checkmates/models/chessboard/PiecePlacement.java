package ch.zhaw.pm3.checkmates.models.chessboard;

import ch.zhaw.pm3.checkmates.exceptions.UnequalBoardsException;


/**
 * Model of PiecePlacement
 *
 * @author nitscman
 */
public class PiecePlacement {

    public String[][] placement = new String[8][8];

    /**
     * Default placement
     */
    public PiecePlacement() {
        placement[0][0] = "R";
        placement[7][0] = "R";

        placement[1][0] = "H";
        placement[6][0] = "H";

        placement[2][0] = "B";
        placement[5][0] = "B";

        placement[4][0] = "K";
        placement[3][0] = "Q";

        placement[0][1] = "P";
        placement[1][1] = "P";
        placement[2][1] = "P";
        placement[3][1] = "P";
        placement[4][1] = "P";
        placement[5][1] = "P";
        placement[6][1] = "P";
        placement[7][1] = "P";

        //White Pieces
        placement[0][7] = "R";
        placement[7][7] = "R";

        placement[1][7] = "H";
        placement[6][7] = "H";

        placement[2][7] = "B";
        placement[5][7] = "B";

        placement[4][7] = "K";
        placement[3][7] = "Q";


        placement[0][6] = "P";
        placement[1][6] = "P";
        placement[2][6] = "P";
        placement[3][6] = "P";
        placement[4][6] = "P";
        placement[5][6] = "P";
        placement[6][6] = "P";
        placement[7][6] = "P";
    }


    /**
     * Setup Placement
     *
     * @param placement of all Pieces
     */
    public PiecePlacement(String[][] placement) {
        this.placement = placement;
    }

    /**
     * Setup Placement with two 8 by 8 array and creates a single Placement
     *
     * @param playerTop player who's placements get flipped (Black)
     * @param playerBot player on Bot (White)
     */
    //ToDo the if condition is strange, since the if the first criteria is met the second criteria is never reached
    public PiecePlacement(String[][] playerTop, String[][] playerBot) throws UnequalBoardsException {
        if ((playerBot.length != playerTop.length || playerBot[0].length != playerTop[0].length) && playerBot.length < 1) {
            throw new UnequalBoardsException();
        }
        String[][] placement = new String[8][8];

        String[][] playerTopFlipped = new String[playerTop.length][playerTop[0].length];
        for (int i = 0; i < playerTopFlipped.length; i++) {
            for (int j = 0; j < playerTop[i].length; j++) {
                playerTopFlipped[i][playerTop[i].length-1 - j] = playerTop[i][j];
            }
        }

        for (int i = 0; i < placement.length; i++) {
            for (int j = 0; j < playerTopFlipped[i].length; j++) {
                String piece = playerTopFlipped[i][j];
                if (piece.length() == 0) {
                    piece = playerTop[placement.length - i][placement.length - j];
                }
                placement[i][j] = piece;
            }
        }
        for (int i = 0; i < placement.length; i++) {
            for (int j = 0; j < playerBot[i].length; j++) {
                String piece = playerBot[i][j];
                if (piece.length() == 0) {
                    piece = playerBot[placement.length - i][placement.length - j];
                }
                placement[i][j + 6] = piece;
            }
        }
        this.placement = placement;
    }

    /**
     * get value of field
     *
     * @param col column to get
     * @param row row to get
     * @return Shorthand for Piece
     */
    public String getPiece(int col, int row) {
        return placement[col][row];
    }
}
