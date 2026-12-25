package chess;

import java.util.ArrayList;

import chess.pieces.Bishop;
import chess.pieces.King;
import chess.pieces.Knight;
import chess.pieces.Pawn;
import chess.pieces.Piece;
import chess.pieces.Queen;
import chess.pieces.Rook;
import utils.DebugWindow;

// הלוח: 64 משבצות ממוספרות 0 עד 63.
// 0 היא הפינה השמאלית התחתונה (צד הלבן), 63 הימנית העליונה (צד השחור).
// משבצת = שורה * 8 + עמודה.   שורה = משבצת / 8.   עמודה = משבצת % 8.
public class Board {

    // בכל תא יש כלי, או null אם המשבצת ריקה
    private Piece[] board;

    // כל המהלכים ששוחקו מתחילת המשחק, לפי הסדר
    private ArrayList<Move> moves;

    // לוח חדש בעמדת הפתיחה. לבן במשבצות 0 עד 15, שחור ב-48 עד 63
    public Board() {
        this.board = new Piece[] { new Rook(Color.WHITE, 0, this), new Knight(Color.WHITE, 1, this),
                new Bishop(Color.WHITE, 2, this),
                new Queen(Color.WHITE, 3, this), new King(Color.WHITE, 4, this),
                new Bishop(Color.WHITE, 5, this),
                new Knight(Color.WHITE, 6, this), new Rook(Color.WHITE, 7, this),
                new Pawn(Color.WHITE, 8, this), new Pawn(Color.WHITE, 9, this),
                new Pawn(Color.WHITE, 10, this),
                new Pawn(Color.WHITE, 11, this), new Pawn(Color.WHITE, 12, this),
                new Pawn(Color.WHITE, 13, this),
                new Pawn(Color.WHITE, 14, this), new Pawn(Color.WHITE, 15, this),
                null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null,
                new Pawn(Color.BLACK, 48, this), new Pawn(Color.BLACK, 49, this),
                new Pawn(Color.BLACK, 50, this),
                new Pawn(Color.BLACK, 51, this), new Pawn(Color.BLACK, 52, this),
                new Pawn(Color.BLACK, 53, this),
                new Pawn(Color.BLACK, 54, this), new Pawn(Color.BLACK, 55, this),
                new Rook(Color.BLACK, 56, this), new Knight(Color.BLACK, 57, this),
                new Bishop(Color.BLACK, 58, this),
                new Queen(Color.BLACK, 59, this), new King(Color.BLACK, 60, this),
                new Bishop(Color.BLACK, 61, this),
                new Knight(Color.BLACK, 62, this), new Rook(Color.BLACK, 63, this) };
        moves = new ArrayList<Move>();
    }

    // מחזירה את כל הכלים לעמדת הפתיחה
    public void resetBoard() {
        this.board = new Piece[] { new Rook(Color.WHITE, 0, this), new Knight(Color.WHITE, 1, this),
                new Bishop(Color.WHITE, 2, this),
                new Queen(Color.WHITE, 3, this), new King(Color.WHITE, 4, this),
                new Bishop(Color.WHITE, 5, this),
                new Knight(Color.WHITE, 6, this), new Rook(Color.WHITE, 7, this),
                new Pawn(Color.WHITE, 8, this), new Pawn(Color.WHITE, 9, this),
                new Pawn(Color.WHITE, 10, this),
                new Pawn(Color.WHITE, 11, this), new Pawn(Color.WHITE, 12, this),
                new Pawn(Color.WHITE, 13, this),
                new Pawn(Color.WHITE, 14, this), new Pawn(Color.WHITE, 15, this),
                null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null,
                new Pawn(Color.BLACK, 48, this), new Pawn(Color.BLACK, 49, this),
                new Pawn(Color.BLACK, 50, this),
                new Pawn(Color.BLACK, 51, this), new Pawn(Color.BLACK, 52, this),
                new Pawn(Color.BLACK, 53, this),
                new Pawn(Color.BLACK, 54, this), new Pawn(Color.BLACK, 55, this),
                new Rook(Color.BLACK, 56, this), new Knight(Color.BLACK, 57, this),
                new Bishop(Color.BLACK, 58, this),
                new Queen(Color.BLACK, 59, this), new King(Color.BLACK, 60, this),
                new Bishop(Color.BLACK, 61, this),
                new Knight(Color.BLACK, 62, this), new Rook(Color.BLACK, 63, this) };
    }

    public boolean isOccupy(int square) {
        return getSquare(square) != null;
    }

    public boolean isOccupy(int x, int y) {
        return isOccupy(y * 8 + x);
    }

    public Color getColor(int square) {
        return getSquare(square).getColor();
    }

    private void setSquare(int square, Piece piece) {
        this.board[square] = piece;
    }

    public Piece getSquare(int square) {
        return this.board[square];
    }

    public Piece getSquare(int x, int y) {
        return getSquare(y * 8 + x);
    }

    public boolean movePiece(Move move) {
        moves.add(move);
        Piece piece = getSquare(move.fromSquare());
        if (piece == null)
            return false;
        for (Move m : piece.getValidMoves()) {
            if (m.toSquare() == move.toSquare()) {

                movePiece(piece, move.toSquare());
                return true;
            }
        }
        return false;
    }

    public void undoMove() {
        resetBoard();
        if(moves.isEmpty()){
            DebugWindow.addLog("No moves to undo.");
            return;
        }
        moves.remove(moves.size() - 1);
        for (Move move : moves) {
            movePiece(getSquare(move.fromSquare()), move.toSquare());
        }
    }

    private void movePiece(Piece piece, int toSquare) {
        boolean castling = piece instanceof King && ((King) piece).canCastle(toSquare);
        setSquare(toSquare, piece);
        setSquare(piece.getSquare(), null);
        piece.moveTo(toSquare);
        if (piece instanceof Pawn) {
            if ((toSquare / 8 == 0 && piece.getColor() == Color.BLACK)
                    || (toSquare / 8 == 7 && piece.getColor() == Color.WHITE)) {
                setSquare(toSquare,
                        new Queen(piece.getColor(), toSquare, this));
            }
        }
        
        if (castling) {
            int row = piece.getColor() == Color.WHITE ? 0 : 56;
            if (toSquare == row + 2) {
                movePiece(getSquare(row), row + 3);
            } else if (toSquare == row + 6) {
                movePiece(getSquare(row + 7), row + 5);
            }
        }
    }

    public Move[] getAllMoves(Color color) {
        Move[] allMoves = new Move[4096];
        int index = 0;

        for (int i = 0; i < 64; i++) {
            if (this.isOccupy(i) && this.getColor(i) == color) {
                Move[] pieceMoves = this.getSquare(i).getValidMoves();
                for (Move pieceMove : pieceMoves) {
                    allMoves[index] = pieceMove;
                    index++;
                }
            }
        }

        Move[] allValidMoves = new Move[index];

        for (int i = 0; i < allValidMoves.length; i++) {
            allValidMoves[i] = allMoves[i];
        }

        return allValidMoves;
    }

    public Piece[] getBoard() {
        return board;
    }
}