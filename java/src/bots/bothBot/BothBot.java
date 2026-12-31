package bots.bothBot;

import chess.Game;
import chess.Move;
import utils.DebugWindow;
import utils.Pair;
import utils.Utils;

public class BothBot {

    private Game game;
    private int bestScore;
    private int maxTime;
    private long startTime;
    private BotConfig config;

    public BothBot(Game game, int maxTime, BotConfig config) {
        this.game = game;
        this.maxTime = maxTime;
        this.config = config;
    }

    /** 
     * Make the bot move on the board.
     * @since v0.1
     */
    public void turn() {
        Move bestMove = null;
        boolean isWhite = this.game.isWhiteTurn();

        this.startTime = Utils.now();

        int alpha = Integer.MIN_VALUE;
        int beta = Integer.MAX_VALUE;
        bestScore = isWhite ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        // DebugWindow.addLog(this.game.getAllMoves().length + " Moves: ");
        int maxDepth = 0;
        while (true) {
            try {
                maxDepth++;
                for (Move move : this.game.getAllMoves()) {

                    this.game.turn(move);
                    int score = miniMax(maxDepth, alpha, beta);
                    this.game.undoTurn();

                    // DebugWindow.addLog("Move: " + move + " Score: " + score);

                    if (isWhite) {
                        if (score > bestScore) {
                            bestMove = move;
                        }
                        alpha = Math.max(alpha, bestScore);
                    } else {
                        if (score < bestScore) {
                            bestMove = move;
                        }
                        beta = Math.min(beta, bestScore);
                    }

                }
            } catch (RuntimeException e) {
                this.game.undoTurn();
                break;
            }
        }
        DebugWindow.addLog("Yuval: Best Move: " + bestMove + " Best Score: " + bestScore + " Time: "
                + ((Utils.now() - this.startTime) / 1000.0) + "s");

        if (bestMove != null) {
            this.game.turn(bestMove);
        }
    }

    /** 
     * Does the Minimax algorithm.
     * @param depth - how deep does this check.
     * @param alpha - the number to cut the search a bit.
     * @param beta - the number to cut the search a bit.
     * @return The evaluating of the board if both players play the best moves.
     * @since v0.1
     */
    public int miniMax(int depth, int alpha, int beta) {

        boolean isWhite = this.game.isWhiteTurn();

        if (this.game.isFinished())
            return isWhite ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        else if (depth == 0) {
            if (Utils.now() - this.startTime > this.maxTime) {
                throw new RuntimeException("Time limit exceeded");
            }
            return evaluateBoard();
        }

        int bestScore = isWhite ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        Move[] moves = this.game.getAllMoves();

        Pair<Move, Integer>[] movesWithOrder = new Pair[moves.length];

        for (int i = 0; i < moves.length; i++){
            this.game.turn(moves[i]);
            int value = evaluateBoard();
            for(int j = 0; j < i - 1; j++){
                if (value > movesWithOrder[j].second()){
                    
                }
            }
            this.game.undoTurn();
        }

        for (Move move : moves) {
            this.game.turn(move);

            int minimaxScore;

            try {

                minimaxScore = miniMax(depth - 1, alpha, beta);

            } catch (RuntimeException e) {

                this.game.undoTurn();
                throw e;

            }

            this.game.undoTurn();

            if (isWhite) {
                if (minimaxScore > bestScore) {
                    bestScore = minimaxScore; // Update bestScore if the current move yields a better score
                }
                alpha = Math.max(alpha, Math.max(bestScore, minimaxScore));
                // Cutoff for White (Maximizer)
                if (beta <= alpha) {
                    break;
                }
            } else {
                if (minimaxScore < bestScore) {
                    bestScore = minimaxScore; // Update bestScore if the current move yields a better score
                }
                beta = Math.min(beta, Math.min(bestScore, minimaxScore));
                // Cutoff for Black (Minimizer)
                if (beta <= alpha) {
                    break;
                }
            }
        }
        return bestScore;
    }

    /** 
     * Evaluate the current board.
     * @return The evaluating of the board.
     * @since v0.1
     */
    private int evaluateBoard() {
        return 0;
    }
}