import java.awt.Color;
import javax.swing.JButton;

public class Player {
    protected String name;
    protected int x, y;
    protected Color color;
    protected GameBoard board;

    public Player(String name, int x, int y, Color color, GameBoard board) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.color = color;
        this.board = board;
        updatePosition();
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean move(int newX, int newY) {
        if (isValidMove(newX, newY)) {
            board.getBoard()[x][y].setBackground(Color.LIGHT_GRAY);
            x = newX;
            y = newY;
            updatePosition();
            return true;
        }
        return false;
    }

    public boolean isValidMove(int newX, int newY) {
        int size = board.getBoardSize();
        return newX >= 0 && newX < size && newY >= 0 && newY < size &&
                board.getBoard()[newX][newY].getBackground() == Color.LIGHT_GRAY;
    }

    public void updatePosition() {
        JButton button = board.getBoard()[x][y];
        button.setBackground(color);
        button.setText(name.substring(0, 1));
    }
}


