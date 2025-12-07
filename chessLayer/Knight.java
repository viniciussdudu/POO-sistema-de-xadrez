package chessLayer;

import boardlayer.Board;
import boardlayer.Position;

public class Knight extends ChessPiece {

    public Knight(Board board, Color color) {
        super(board, color);
    }

    @Override
    public String toString() {
        return "N"; // Notação internacional: N para Knight
    }

    private boolean canMove(Position pos) {
        return getBoard().positionExists(pos) &&
               (!getBoard().thereIsAPiece(pos) ||
                isThereOpponentPiece(pos));
    }

    @Override
    public boolean[][] possibleMoves() {

        boolean[][] mat = new boolean[getBoard().getRows()][getBoard().getColumns()];
        Position p = new Position(0, 0);

        int[][] moves = {
            {-2, -1},
            {-2, +1},
            {-1, -2},
            {-1, +2},
            {+1, -2},
            {+1, +2},
            {+2, -1},
            {+2, +1}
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
