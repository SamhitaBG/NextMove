
import java.awt.Graphics;
import java.awt.Color;

public class Pawn extends Piece {
    public Pawn(int x, int y, boolean isWhite) {
        super(x, y, isWhite);
    }

    @Override
    public boolean isValidMove(int newX, int newY, Piece[][] board) {
        int direction = isWhite ? 1 : -1;
        if (x == newX && board[newX][newY] == null) {
            if (Math.abs(newY - this.y) == 1) {
                return true;
            }
        }
        if (Math.abs(x - newX) == 1 && Math.abs(newY - this.y) == 1) {
            Piece target = board[newX][newY];
            return target != null && target.isWhite() != this.isWhite();
        }
        return false;
    }

    @Override
    public String getSymbol() {
        return isWhite ? "♙" : "♟";
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(isWhite ? Color.BLACK : Color.WHITE);
        g.drawString(getSymbol(), x * 64 + 24, y * 64 + 40);
    }
}
