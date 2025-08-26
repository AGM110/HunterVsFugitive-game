import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class GameBoard extends JFrame {
    private int boardSize;
    private JButton[][] board;
    protected Player fugitive;
    protected Player[] hunters;
    private GameLogic gameLogic;

    public GameBoard() {
        setTitle("Hunting Game");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        selectBoardSize();
        setFocusable(true);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int confirm = JOptionPane.showConfirmDialog(
                        GameBoard.this,
                        "Are you sure you want to exit the game?",
                        "Exit Confirmation",
                        JOptionPane.YES_NO_OPTION
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
    }

    public void initialize() {

        getContentPane().removeAll();
        setupBoard();
        initializePlayers();
        gameLogic = new GameLogic(this, fugitive, hunters);

        setSize(boardSize * 100, boardSize * 100);
        setVisible(true);
        addKeyListener(gameLogic);
    }


    public void selectBoardSize() {
        String[] options = {"3x3", "5x5", "7x7"};
        int choice = JOptionPane.showOptionDialog(this, "Select Board Size", "Board Size",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        if (choice >= 0) {
            boardSize = (choice + 1) * 2 + 1;
        } else {
            System.exit(0);
        }
    }

    public void setupBoard() {
        getContentPane().removeAll();
        setLayout(new GridLayout(boardSize, boardSize));
        board = new JButton[boardSize][boardSize];

        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                JButton button = new JButton();
                button.setFocusable(false);
                button.setBackground(Color.LIGHT_GRAY);
                add(button);
                board[i][j] = button;
            }
        }
    }



    public void initializePlayers() {
        int center = boardSize / 2;
        if (fugitive == null) {
            fugitive = new Player("Fugitive", center, center, Color.RED, this);
        } else {
            fugitive.move(center, center);
        }

        if (hunters == null || hunters.length != 4) {
            hunters = new Player[4];
        }

        hunters[0] = new Hunter("Hunter1", 0, 0, Color.BLUE, this);
        hunters[1] = new Hunter("Hunter2", 0, boardSize - 1, Color.BLUE, this);
        hunters[2] = new Hunter("Hunter3", boardSize - 1, 0, Color.BLUE, this);
        hunters[3] = new Hunter("Hunter4", boardSize - 1, boardSize - 1, Color.BLUE, this);
    }




    public JButton[][] getBoard() {
        return board;
    }

    public int getBoardSize() {
        return boardSize;
    }

    public void startNewGame() {
        gameLogic = new GameLogic(this, fugitive, hunters);
        gameLogic.isGameEnded = false;
        initialize();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameBoard game = new GameBoard();
            game.initialize();
        });
    }
}





