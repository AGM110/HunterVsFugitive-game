import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.*;
import static org.junit.jupiter.api.Assertions.*;


public class ThreeSizeBoardTest { private GameBoard gameBoard;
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
        assertEquals(3, gameBoard.getBoardSize(), "Board size should be 3");
    }

    @Test
    public void testFugitiveInitialPosition() {
        int centerX = gameBoard.fugitive.getX();
        int centerY = gameBoard.fugitive.getY();
        assertEquals(1, centerX, "Fugitive should start at X = 1");
        assertEquals(1, centerY, "Fugitive should start at Y = 1");
    }

    @Test
    public void testHunterInitialPositions() {
        assertEquals(0, gameBoard.hunters[0].getX(), "Hunter 1 should be at (0,0)");
        assertEquals(0, gameBoard.hunters[0].getY(), "Hunter 1 should be at (0,0)");

        assertEquals(0, gameBoard.hunters[1].getX(), "Hunter 2 should be at (0,2)");
        assertEquals(2, gameBoard.hunters[1].getY(), "Hunter 2 should be at (0,2)");

        assertEquals(2, gameBoard.hunters[2].getX(), "Hunter 3 should be at (2,0)");
        assertEquals(0, gameBoard.hunters[2].getY(), "Hunter 3 should be at (2,0)");

        assertEquals(2, gameBoard.hunters[3].getX(), "Hunter 4 should be at (2,2)");
        assertEquals(2, gameBoard.hunters[3].getY(), "Hunter 4 should be at (2,2)");
    }

    @Test
    public void testFugitiveMovement() {
        int startX = gameBoard.fugitive.getX();
        int startY = gameBoard.fugitive.getY();
        gameBoard.fugitive.move(startX - 1, startY);
        assertEquals(startX - 1, gameBoard.fugitive.getX(), "Fugitive X position should change after moving up");
        assertEquals(startY, gameBoard.fugitive.getY(), "Fugitive Y position should remain the same");
    }
    @Test
    public void testGameOverDraw() {
        gameLogic.moveCount = gameLogic.maxMoves;
        gameLogic.checkGameOver();
        assertTrue(gameLogic.isGameEnded, "The game should have ended after maximum moves");
    }


}
