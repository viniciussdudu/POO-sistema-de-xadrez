package chessLayer;

import boardlayer.Board;
import boardlayer.Position;

public class Queen extends ChessPiece {

    public Queen(Board board, Color color) {
        super(board, color);
    }

    @Override
    public String toString() {
        return "Q";
    }

    @Override
    public boolean[][] possibleMoves() {

        boolean[][] mat = new boolean[getBoard().getRows()][getBoard().getColumns()];

        Position p = new Position(0, 0);

        // Movimentação da Rainha = Torre + Bispo
        int[][] moves = {
                { -1, 0 }, // cima
                { +1, 0 }, // baixo
                { 0, -1 }, // esquerda
                { 0, +1 }, // direita
                { -1, -1 }, // diagonal sup-esq
                { -1, +1 }, // diagonal sup-dir
                { +1, -1 }, // diagonal inf-esq
                { +1, +1 } // diagonal inf-dir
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