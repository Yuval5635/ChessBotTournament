package chess.pieces;

import chess.Board;
import chess.Color;
import chess.Move;

public abstract class Piece {

    protected Color color;
    protected int square;
    protected Board board;

    protected Piece(Color color, int square, Board board) {
        this.color = color;
        this.square = square;
        this.board = board;
    }

    /** 
     * Get the current square of the piece.
     * @return the index of the square.
     * @since v0.1
     */
    public int getSquare() {
        return this.square;
    }

    /** 
     * Getting the piece's color.
     * @return The color.
     * @since v0.1
     */
    public Color getColor() {
        return this.color;
    }

    /** 
     * Move the piece to the square that entered.
     * @param square - the square to move to.
     * @since v0.1
     */
    public void moveTo(int square) {
        this.square = square;
    }

    /** 
     * Check if a square is on the board (0-63).
     * @param square - the square to check.
     * @return If the square is valid.
     * @since v0.1
     */
    public boolean isValidSquare(int square) {
        return square < 64 && square >= 0;
    }

    /** 
     * Check if a square is on the board.
     * @param rowOffset - the row to check.
     * @param colOffset - the col to check.
     * @return If the square is valid
     * @since v0.1
     */
    public boolean isValidSquare(int rowOffset, int colOffset) {
        int row = (this.square / 8) + rowOffset;
        int col = (this.square % 8) + colOffset;
        return row < 8 && row >= 0 && col < 8 && col >= 0;
    }

    /** 
     * Check if a destination square is on the board.
     * @param rowOffset - the row to check.
     * @param colOffset - the col to check.
     * @return If the square is valid
     * @since v0.1
     */
    protected boolean isValidDestination(int rowOffset, int colOffset) {
        int row = (this.square / 8) + rowOffset;
        int col = (this.square % 8) + colOffset;
        return isValidSquare(rowOffset, colOffset)
                && ((!this.board.isOccupy(row * 8 + col)) || this.board.getColor(row * 8 + col) != this.color);
    }

    public abstract Move[] getValidMoves();

    public abstract Move[] getMovesWithDeffence();

    public abstract Piece copy(Board newBoard);
}
