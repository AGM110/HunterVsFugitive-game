import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.*;

public class FiveSizeBoardTest {
    private GameBoard gameBoard;
    private GameLogic gameLogic;
    private Player fugitive;
    private Player[] hunters;

    @BeforeEach
    void setUp() {
        gameBoard = new GameBoard();
        gameBoard.initialize();
        fugitive = new Player("Fugitive", gameBoard.getBoardSize() / 2, gameBoard.getBoardSize() / 2, Color.RED, gameBoard);
        hunters = new Player[]{
                new Hunter("Hunter1", 0, 0, Color.BLUE, gameBoard),
                new Hunter("Hunter2", 0, gameBoard.getBoardSize() - 1, Color.BLUE, gameBoard),
                new Hunter("Hunter3", gameBoard.getBoardSize() - 1, 0, Color.BLUE, gameBoard),
                new Hunter("Hunter4", gameBoard.getBoardSize() - 1, gameBoard.getBoardSize() - 1, Color.BLUE, gameBoard)
        };
        gameLogic = new GameLogic(gameBoard, fugitive, hunters);}

    @Test
    public void testBoardSize() {
        GameBoard gameBoard = new GameBoard();
        gameBoard.selectBoardSize();
        assertEquals(5, gameBoard.getBoardSize());
    }

    @Test
    public void testFugitiveInitialPosition() {
        GameBoard gameBoard = new GameBoard();
        gameBoard.selectBoardSize();
        gameBoard.initialize();
        Player fugitive = gameBoard.fugitive;
        assertEquals(2, fugitive.getX());
        assertEquals(2, fugitive.getY());
    }

    @Test
    void testFugitiveMoveOutOfBounds() {
        assertFalse(fugitive.move(-1, -1), "Fugitive should not be able to move out of bounds");
    }


    @Test
    void testFugitiveSurrounded() {
        fugitive.move(1, 1);
        hunters[0].move(0, 1);
        hunters[1].move(2, 1);
        hunters[2].move(1, 0);
        hunters[3].move(1, 2);
        assertTrue(gameLogic.isFugitiveSurrounded(), "Fugitive should be surrounded by hunters so game can end");
    }


    @Test
    void testHunterMovesTowardCorneredFugitive() {
        fugitive.move(gameBoard.getBoardSize() - 2, gameBoard.getBoardSize() - 2);
        hunters[0].move(0, 0);
        int initialHunterX = hunters[0].getX();
        int initialHunterY = hunters[0].getY();
        ((Hunter) hunters[0]).moveTowardsFugitive(fugitive);
        assertTrue(hunters[0].getX() > initialHunterX || hunters[0].getY() > initialHunterY,
                "Hunter should move closer to the fugitive near the corner.");
    }



}
