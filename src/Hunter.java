import java.awt.Color;

public class Hunter extends Player {

    public Hunter(String name, int x, int y, Color color, GameBoard board) {
        super(name, x, y, color, board);
    }

    public void moveTowardsFugitive(Player fugitive) {
        int fugitiveX = fugitive.getX();
        int fugitiveY = fugitive.getY();
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};


        for (int i = 0; i < 4; i++) {
            int newX = x + dx[i];
            int newY = y + dy[i];
            if (isValidMove(newX, newY) &&
                    (Math.abs(fugitiveX - newX) + Math.abs(fugitiveY - newY)) <
                            (Math.abs(fugitiveX - x) + Math.abs(fugitiveY - y))) {
                move(newX, newY);
                return;
            }
        }

        for (int i = 0; i < 4; i++) {
            int newX = x + dx[i];
            int newY = y + dy[i];
            if (isValidMove(newX, newY)) {
                move(newX, newY);
                break;
            }
        }
    }
}



