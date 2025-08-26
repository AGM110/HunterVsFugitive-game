import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameLogic extends KeyAdapter {
    private GameBoard board;
    private Player fugitive;
    private Player[] hunters;
    protected int maxMoves;
    protected int moveCount;
    private int currentHunterIndex = 0;
    public boolean isGameEnded = false;

    public GameLogic(GameBoard board, Player fugitive, Player[] hunters) {
        this.board = board;
        this.fugitive = fugitive;
        this.hunters = hunters;
        this.maxMoves = 4 * board.getBoardSize();
        this.moveCount = 0;
    }


    @Override
    public void keyPressed(KeyEvent e) {
        if (isGameEnded) {
            return;
        }

        int key = e.getKeyCode();
        if (moveCount < maxMoves && !isFugitiveSurrounded()) {
            boolean validMove = false;

            if (key == KeyEvent.VK_UP) validMove = fugitive.move(fugitive.getX() - 1, fugitive.getY());
            else if (key == KeyEvent.VK_DOWN) validMove = fugitive.move(fugitive.getX() + 1, fugitive.getY());
            else if (key == KeyEvent.VK_LEFT) validMove = fugitive.move(fugitive.getX(), fugitive.getY() - 1);
            else if (key == KeyEvent.VK_RIGHT) validMove = fugitive.move(fugitive.getX(), fugitive.getY() + 1);

            if (validMove) {
                moveCount++;
                moveSelectedHunter();
                checkGameOver();
            }
        }
    }

    public void moveSelectedHunter() {
        Player currentHunter = hunters[currentHunterIndex];
        if (currentHunter instanceof Hunter) {
            ((Hunter) currentHunter).moveTowardsFugitive(fugitive);
        }
        currentHunterIndex = (currentHunterIndex + 1) % hunters.length;
    }

    public boolean isFugitiveSurrounded() {
        int x = fugitive.getX();
        int y = fugitive.getY();
        boolean surrounded = true;
        surrounded &= !fugitive.isValidMove(x + 1, y);
        surrounded &= !fugitive.isValidMove(x - 1, y);
        surrounded &= !fugitive.isValidMove(x, y + 1);
        surrounded &= !fugitive.isValidMove(x, y - 1);
        return surrounded;
    }

    public void checkGameOver() {
        if (isFugitiveSurrounded()) {
            isGameEnded = true;
            JOptionPane.showMessageDialog(board, "Hunter wins!");
            board.initialize();
        } else if (moveCount >= maxMoves) {
            isGameEnded = true;
            JOptionPane.showMessageDialog(board, "It's a Draw!");
            board.initialize();
        }
    }
}
