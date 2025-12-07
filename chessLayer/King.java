package chessLayer;

import boardlayer.Board;
import boardlayer.Position;

public class King extends ChessPiece {

    public King(Board board, Color color) {
        super(board, color);
    }

    @Override
    public String toString() {
        return "K";
    }

    private boolean canMove(Position pos) {
        return getBoard().positionExists(pos) &&
               (!getBoard().thereIsAPiece(pos) ||
                isThereOpponentPiece(pos));
    }

    @Override
    public boolean[][] possibleMoves() {

        boolean[][] mat = new boolean[getBoard().getRows()][getBoard().getColumns()];

        Position p = new Position(0,0);

        int[][] moves = {
            {-1, 0},
            {+1, 0},
            {0, -1},
            {0, +1},
            {-1, -1},
            {-1, +1},
            {+1, -1},
            {+1, +1}
        };

        for (int[] m : moves) {
            p.setValues(position.getRow() + m[0], position.getColumn() + m[1]);
            if (canMove(p)) {
                mat[p.getRow()][p.getColumn()] = true;
            }
        }

        return mat;
    }
}
