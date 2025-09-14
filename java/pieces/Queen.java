

import java.awt.Graphics;
import java.awt.Color;

public class Queen extends Piece {
    public Queen(int x, int y, boolean isWhite) {
        super(x, y, isWhite);
    }

    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] board) {
        int dx = Math.abs(newX - this.x);
        int dy = Math.abs(newY - this.y);
        
        if (dx == dy) {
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

        if (dx == 0 || dy == 0) {
            if (dx == 0) {
                for (int i = Math.min(this.y, newY) + 1; i < Math.max(this.y, newY); i++) {
                    if (board[x][i] != null) return false;
                }
            } else {
                for (int i = Math.min(this.x, newX) + 1; i < Math.max(this.x, newX); i++) {
                    if (board[i][y] != null) return false;
                }
            }
            return true;
        }

        return false;
    }

    @Override
    public String getSymbol() {
        return isWhite ? "♕" : "♛";
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(isWhite ? Color.BLACK : Color.WHITE);
        g.drawString(getSymbol(), x * 64 + 24, y * 64 + 40);
    }
}
