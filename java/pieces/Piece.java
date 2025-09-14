
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;

public abstract class Piece {
    protected int x, y;
    protected boolean isWhite;

    public Piece(int x, int y, boolean isWhite) {
        this.x = x;
        this.y = y;
        this.isWhite = isWhite;
    }

    // Checks whether a move is valid for this piece
    public abstract boolean isValidMove(int newX, int newY, Piece[][] board);

    // Getters and Setters
    public void setX(int newX) {
        this.x = newX;
    }

    public void setY(int newY) {
        this.y = newY;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isWhite() {
        return isWhite;
    }

    // Each piece must return its symbol (like ♔, ♞, etc.)
    public abstract String getSymbol();

    // Draw the piece centered in a square
    public void draw(Graphics g) {
        g.setColor(isWhite ? Color.WHITE : Color.BLACK);
        g.setFont(new Font("SansSerif", Font.BOLD, 36));
        g.drawString(getSymbol(), x * 80 + 25, y * 80 + 55);
    }
}
