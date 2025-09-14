
import java.awt.Graphics;
import java.awt.Color;

public class Knight extends Piece {
    public Knight(int x, int y, boolean isWhite) {
        super(x, y, isWhite);
    }

    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] board) {
        int dx = Math.abs(newX - this.x);
        int dy = Math.abs(newY - this.y);
        return (dx == 2 && dy == 1) || (dx == 1 && dy == 2);
    }

    @Override
    public String getSymbol() {
        return isWhite ? "♘" : "♞";
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(isWhite ? Color.BLACK : Color.WHITE);
        g.drawString(getSymbol(), x * 64 + 24, y * 64 + 40);
    }
}
