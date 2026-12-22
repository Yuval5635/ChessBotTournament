package chess;

import bots.kfirBot.ChessBot;
import bots.yuvalBot.YuvalBot;
import utils.DebugWindow;

public class Main {
    private Game game;
    YuvalBot yuvalChessBot;
    ChessBot chessBot;

    public Main() {
        this.game = new Game();
        this.yuvalChessBot = new YuvalBot(game, 3);
        this.chessBot = new ChessBot(game, 5);
        DebugWindow.addLog("Setup complete");
    }

    public Board getBoard() {
        return game.getBoard();
    }

    public void update() {
        if(isWin()) {
            DebugWindow.addLog("Game Over!");
            return;
        }
        if (isWhiteTurn()) {
            yuvalChessBot.turn();
        } else if (!isWin()) {
            // תור הבוט
            chessBot.turn();
        }
    
    }

    public boolean isMoveValid(String moveStr) {
        if (moveStr == null || moveStr.trim().isEmpty()) {
            return false;
        }
        String[] parts = moveStr.split(" ");
        if (parts.length != 2) {
            return false;
        }
        try {
            int fromSquare = Integer.parseInt(parts[0]);
            int toSquare = Integer.parseInt(parts[1]);
            return isMoveValid(fromSquare, toSquare);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean isMoveValid(int fromSquare, int toSquare) {
        return game.isMoveValid(fromSquare, toSquare);
    }

    public boolean turn(int fromSquare, int toSquare) {
        return game.turn(new Move(fromSquare, toSquare));
    }

    public boolean isWhiteTurn() {
        return game.isWhiteTurn();
    }

    public boolean isWin() {
        return game.isFinished();
    }
}