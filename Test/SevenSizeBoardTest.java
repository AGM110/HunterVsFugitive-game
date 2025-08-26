import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.*;
import static org.junit.jupiter.api.Assertions.*;

class SevenSizeBoardTest {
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
        gameLogic = new GameLogic(gameBoard, fugitive, hunters);
    }



    @Test
    void testFugitiveNotSurroundedWithOpenPath() {
        fugitive.move(1, 1);
        hunters[0].move(0, 1);
        hunters[1].move(2, 1);
        hunters[2].move(1, 0);
        assertFalse(gameLogic.isFugitiveSurrounded(), "Fugitive should not be considered surrounded when there is an open path.");
    }


    @Test
    void testHunterMovementRestriction() {
        hunters[0].move(3, 3);
        assertFalse(hunters[0].move(-1, -1), "Hunter should not move out of bounds");
    }


    @Test
    void testGameEndsWhenFugitiveIsSurrounded() {
        fugitive.move(1, 1);
        hunters[0].move(0, 1);
        hunters[1].move(2, 1);
        hunters[2].move(1, 0);
        hunters[3].move(1, 2);
        gameLogic.checkGameOver();
        assertTrue(gameLogic.isGameEnded, "Game should end when fugitive is surrounded");
    }


    @Test
    void testNewGameResetsGameState() {
        gameBoard.startNewGame();
        assertFalse(gameLogic.isGameEnded, "Game state should be reset on starting a new game");
        assertEquals(0, gameLogic.moveCount, "Move count should be reset on starting a new game");
    }


    @Test
    void testFugitiveSurroundedWithoutMoves() {
        fugitive.move(1, 1);
        hunters[0].move(0, 1);
        hunters[1].move(2, 1);
        hunters[2].move(1, 0);
        hunters[3].move(1, 2);
        assertTrue(gameLogic.isFugitiveSurrounded(), "Fugitive should be unable to move when surrounded");
    }
}
