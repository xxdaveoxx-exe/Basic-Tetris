import java.awt.*;
import java.util.Random;

public class Tetris {
    private Point[] shape;
    private Color color;

    private Tetris(Point[] shape, Color color) {
        this.shape = shape;
        this.color = color;
    }

    public Point[] getShape() {
        return shape;
    }

    public Color getColor() {
        return color;
    }

    public Tetris rotate() {
        Point[] rotated = new Point[shape.length];
        for (int i = 0; i < shape.length; i++) {
            rotated[i] = new Point(-shape[i].y, shape[i].x);
        }
        return new Tetris(rotated, color);
    }

    public static Tetris getRandomTetris() {
        Point[][] shapes = {
            {new Point(0, 0), new Point(1, 0), new Point(0, 1), new Point(1, 1)}, // O
            {new Point(0, 0), new Point(-1, 0), new Point(1, 0), new Point(2, 0)}, // I
            {new Point(0, 0), new Point(-1, 0), new Point(0, 1), new Point(1, 1)}, // S
            {new Point(0, 0), new Point(1, 0), new Point(0, 1), new Point(-1, 1)}, // Z
            {new Point(0, 0), new Point(-1, 0), new Point(1, 0), new Point(0, 1)}, // T
            {new Point(0, 0), new Point(-1, 0), new Point(0, 1), new Point(0, 2)}, // L
            {new Point(0, 0), new Point(1, 0), new Point(0, 1), new Point(0, 2)}   // J
        };

        Color[] colors = {
            Color.YELLOW, Color.CYAN, Color.GREEN, Color.RED,
            Color.MAGENTA, Color.ORANGE, Color.BLUE
        };

        int i = new Random().nextInt(shapes.length);
        return new Tetris(shapes[i], colors[i]);
    }
}