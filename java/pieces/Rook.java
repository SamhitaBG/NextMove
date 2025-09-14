
import java.awt.Graphics;
import java.awt.Color;

public class Rook extends Piece {
    public Rook(int x, int y, boolean isWhite) {
        super(x, y, isWhite);
    }

    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] board) {
        if (x != newX && y != newY) return false;

        if (x == newX) {
            for (int i = Math.min(y, newY) + 1; i < Math.max(y, newY); i++) {
                if (board[x][i] != null) return false;
            }
        } else {
            for (int i = Math.min(x, newX) + 1; i < Math.max(x, newX); i++) {
                if (board[i][y] != null) return false;
            }
        }

        return true;
    }

    @Override
    public String getSymbol() {
        return isWhite ? "♖" : "♜";
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(isWhite ? Color.BLACK : Color.WHITE);
        g.drawString(getSymbol(), x * 64 + 24, y * 64 + 40);
    }
}
