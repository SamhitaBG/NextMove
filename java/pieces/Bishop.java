
import java.awt.Graphics;
import java.awt.Color;

public class Bishop extends Piece {
    public Bishop(int x, int y, boolean isWhite) {
        super(x, y, isWhite);
    }

    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] board) {
        int dx = Math.abs(newX - this.x);
        int dy = Math.abs(newY - this.y);
        if (dx != dy) return false;

        int stepX = (newX - x) > 0 ? 1 : -1;
        int stepY = (newY - y) > 0 ? 1 : -1;
        int currentX = x + stepX;
        int currentY = y + stepY;

        while (currentX != newX && currentY != newY) {
            if (board[currentX][currentY] != null) return false;
            currentX += stepX;
            currentY += stepY;
        }

        return true;
    }

    @Override
    public String getSymbol() {
        return isWhite ? "♗" : "♝";
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(isWhite ? Color.BLACK : Color.WHITE);
        g.drawString(getSymbol(), x * 64 + 24, y * 64 + 40);
    }
}
