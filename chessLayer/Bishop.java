package chessLayer;

import boardlayer.Board;
import boardlayer.Position;

public class Bishop extends ChessPiece {

    public Bishop(Board board, Color color) {
        super(board, color);
    }

    @Override
    public String toString() {
        return "B";
    }

    @Override
    public boolean[][] possibleMoves() {

        boolean[][] mat = new boolean[getBoard().getRows()][getBoard().getColumns()];
        Position p = new Position(0, 0);

        // Direções diagonais
        int[][] moves = {
            {-1, -1},
            {-1, +1},
            {+1, -1},
            {+1, +1}
        };

        for (int[] m : moves) {

            p.setValues(position.getRow() + m[0], position.getColumn() + m[1]);

            while (getBoard().positionExists(p) && !getBoard().thereIsAPiece(p)) {
                mat[p.getRow()][p.getColumn()] = true;
                p.setValues(p.getRow() + m[0], p.getColumn() + m[1]);
            }

            if (getBoard().positionExists(p) && isThereOpponentPiece(p)) {
                mat[p.getRow()][p.getColumn()] = true;
            }
        }

        return mat;
    }
}
