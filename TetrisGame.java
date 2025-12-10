import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Timer;
import java.util.TimerTask;

public class TetrisGame extends JPanel implements ActionListener {
    private final int BOARD_WIDTH = 10;
    private final int BOARD_HEIGHT = 20;
    private final int CELL_SIZE = 30;

    private Timer timer;
    private boolean isFalling = false;
    private Tetris currentPiece;
    private int currentX = 0, currentY = 0;
    private Color[][] board;

    public TetrisGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * CELL_SIZE, BOARD_HEIGHT * CELL_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        board = new Color[BOARD_HEIGHT][BOARD_WIDTH];
        spawnPiece();
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                gameLoop();
            }
        }, 0, 500);
    }

    private void gameLoop() {
        if (canMove(currentPiece, currentX, currentY + 1)) {
            currentY++;
        } else {
            placePiece();
            clearLines();
            spawnPiece();
        }
        repaint();
    }

    private void spawnPiece() {
        currentPiece = Tetris.getRandomTetris();
        currentX = BOARD_WIDTH / 2 - 1;
        currentY = 0;
        if (!canMove(currentPiece, currentX, currentY)) {
            timer.cancel();
            JOptionPane.showMessageDialog(this, "Game Over");
        }
    }

    private boolean canMove(Tetris Tetris, int x, int y) {
        for (Point p : Tetris.getShape()) {
            int newX = p.x + x;
            int newY = p.y + y;
            if (newX < 0 || newX >= BOARD_WIDTH || newY < 0 || newY >= BOARD_HEIGHT)
                return false;
            if (board[newY][newX] != null)
                return false;
        }
        return true;
    }

    private void placePiece() {
        for (Point p : currentPiece.getShape()) {
            board[currentY + p.y][currentX + p.x] = currentPiece.getColor();
        }
    }

    private void clearLines() {
        for (int row = BOARD_HEIGHT - 1; row >= 0; row--) {
            boolean fullLine = true;
            for (int col = 0; col < BOARD_WIDTH; col++) {
                if (board[row][col] == null) {
                    fullLine = false;
                    break;
                }
            }
            if (fullLine) {
                for (int r = row; r > 0; r--) {
                    board[r] = board[r - 1];
                }
                board[0] = new Color[BOARD_WIDTH];
                row++; // Recheck this row
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int row = 0; row < BOARD_HEIGHT; row++) {
            for (int col = 0; col < BOARD_WIDTH; col++) {
                if (board[row][col] != null) {
                    g.setColor(board[row][col]);
                    g.fillRect(col * CELL_SIZE, row * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                }
            }
        }
        g.setColor(currentPiece.getColor());
        for (Point p : currentPiece.getShape()) {
            g.fillRect((currentX + p.x) * CELL_SIZE, (currentY + p.y) * CELL_SIZE, CELL_SIZE, CELL_SIZE);
        }
    }

    private class TAdapter extends KeyAdapter {
        public void keyPressed(KeyEvent e) {
            int keycode = e.getKeyCode();
            switch (keycode) {
                case KeyEvent.VK_LEFT:
                    if (canMove(currentPiece, currentX - 1, currentY)) currentX--;
                    break;
                case KeyEvent.VK_RIGHT:
                    if (canMove(currentPiece, currentX + 1, currentY)) currentX++;
                    break;
                case KeyEvent.VK_DOWN:
                    if (canMove(currentPiece, currentX, currentY + 1)) currentY++;
                    break;
                case KeyEvent.VK_UP:
                    Tetris rotated = currentPiece.rotate();
                    if (canMove(rotated, currentX, currentY)) currentPiece = rotated;
                    break;
            }
            repaint();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Tetris");
        TetrisGame game = new TetrisGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}