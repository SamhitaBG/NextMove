import pieces.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class Board extends JPanel implements MouseListener, MouseMotionListener {
    public Piece[][] board;
    public static final int TILE_SIZE = 64;
    public static final int WIDTH = TILE_SIZE * 8;
    public static final int HEIGHT = TILE_SIZE * 8;

    private int currentX = -1, currentY = -1;
    private int newX = -1, newY = -1;
    private boolean dragging = false;

    private java.util.List<String> moveLog = new ArrayList<>();
    private Stack<Move> moveHistory = new Stack<>();

    public Board() {
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.addMouseListener(this);
        this.addMouseMotionListener(this);
        board = new Piece[8][8];
        initializePieces();
    }

    private void initializePieces() {
        for (int i = 0; i < 8; i++) {
            board[i][1] = new Pawn(i, 1, false);
            board[i][6] = new Pawn(i, 6, true);
        }

        board[0][0] = new Rook(0, 0, false);
        board[7][0] = new Rook(7, 0, false);
        board[0][7] = new Rook(0, 7, true);
        board[7][7] = new Rook(7, 7, true);

        board[1][0] = new Knight(1, 0, false);
        board[6][0] = new Knight(6, 0, false);
        board[1][7] = new Knight(1, 7, true);
        board[6][7] = new Knight(6, 7, true);

        board[2][0] = new Bishop(2, 0, false);
        board[5][0] = new Bishop(5, 0, false);
        board[2][7] = new Bishop(2, 7, true);
        board[5][7] = new Bishop(5, 7, true);

        board[3][0] = new Queen(3, 0, false);
        board[3][7] = new Queen(3, 7, true);

        board[4][0] = new King(4, 0, false);
        board[4][7] = new King(4, 7, true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw board tiles
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if ((row + col) % 2 == 0) {
                    g.setColor(Color.WHITE);
                } else {
                    g.setColor(Color.GRAY);
                }
                g.fillRect(row * TILE_SIZE, col * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }
        }

        // Draw pieces
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = board[x][y];
                if (piece != null && (x != currentX || y != currentY || !dragging)) {
                    drawPiece((Graphics2D) g, piece, x, y);
                }
            }
        }

        // Draw dragged piece
        if (dragging && currentX != -1 && currentY != -1) {
            Piece dragged = board[currentX][currentY];
            if (dragged != null) {
                drawPiece((Graphics2D) g, dragged, currentX, currentY, true);
            }
        }
    }

    // 🧩 New helper method to draw pieces with scaling and outline
    private void drawPiece(Graphics2D g2, Piece piece, int x, int y) {
        drawPiece(g2, piece, x, y, false);
    }

    private void drawPiece(Graphics2D g2, Piece piece, int x, int y, boolean isDragging) {
        String symbol = piece.getSymbol();
        boolean isWhite = piece.isWhite();

        int drawX = isDragging ? MouseInfo.getPointerInfo().getLocation().x - getLocationOnScreen().x - TILE_SIZE / 2 : x * TILE_SIZE;
        int drawY = isDragging ? MouseInfo.getPointerInfo().getLocation().y - getLocationOnScreen().y - TILE_SIZE / 2 : y * TILE_SIZE;

        Font font = new Font("Serif", Font.BOLD, TILE_SIZE - 10);
        g2.setFont(font);
        FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(symbol);
        int textHeight = fm.getAscent();

        int centerX = drawX + (TILE_SIZE - textWidth) / 2;
        int centerY = drawY + (TILE_SIZE + textHeight) / 2 - 6;

        if (isWhite) {
            g2.setColor(Color.BLACK);
            g2.drawString(symbol, centerX + 1, centerY + 1); // Shadow/outline
            g2.setColor(Color.WHITE);
        } else {
            g2.setColor(Color.BLACK);
        }

        g2.drawString(symbol, centerX, centerY);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        currentX = e.getX() / TILE_SIZE;
        currentY = e.getY() / TILE_SIZE;
        dragging = true;
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        newX = e.getX() / TILE_SIZE;
        newY = e.getY() / TILE_SIZE;

        if (isInBounds(currentX, currentY) && isInBounds(newX, newY)) {
            Piece selected = board[currentX][currentY];
            if (selected != null && selected.isValidMove(newX, newY, board)) {
                Piece captured = board[newX][newY];
                moveLog.add(selected.getSymbol() + ": (" + currentX + "," + currentY + ") -> (" + newX + "," + newY + ")");
                moveHistory.push(new Move(currentX, currentY, newX, newY, selected, captured));
                board[newX][newY] = selected;
                board[currentX][currentY] = null;
                selected.setX(newX);
                selected.setY(newY);
            
                if (captured instanceof King) {
                    JOptionPane.showMessageDialog(this,
                        (captured.isWhite() ? "Black" : "White") + " wins! King captured.",
                        "Game Over", JOptionPane.INFORMATION_MESSAGE);
                }
            }
            
        }
        dragging = false;
        repaint();
    }

    private boolean isInBounds(int x, int y) {
        return x >= 0 && y >= 0 && x < 8 && y < 8;
    }

    public void resetBoard() {
        // Clear the board by setting all positions to null
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                board[i][j] = null;
            }
        }
    
        // Reinitialize the pieces
        initializePieces();
        moveHistory.clear();
        moveLog.clear();
        repaint();
    }
    

    public void undoMove() {
        if (!moveHistory.isEmpty()) {
            Move last = moveHistory.pop();
            board[last.fromX][last.fromY] = last.movedPiece;
            board[last.toX][last.toY] = last.capturedPiece;
            last.movedPiece.setX(last.fromX);
            last.movedPiece.setY(last.fromY);
            moveLog.remove(moveLog.size() - 1);
            repaint();
        }
    }
    public void showMoveLogPopup() {
        StringBuilder sb = new StringBuilder();
        for (String move : moveLog) {
            sb.append(move).append("\n");
        }
    
        JTextArea textArea = new JTextArea(sb.toString(), 15, 30);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
    
        JOptionPane.showMessageDialog(this, scrollPane, "Move Log", JOptionPane.INFORMATION_MESSAGE);
    }
    

    public void exportMoveLog(String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String move : moveLog) {
                writer.write(move);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

   /* private String getBoardState() {
        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 8; x++) {
                Piece piece = board[x][y];
                sb.append(piece == null ? "." : piece.getSymbol());
            }
            sb.append("\n");
        }
        return sb.toString();
    }*/

    @Override public void mouseDragged(MouseEvent e) { repaint(); }
    @Override public void mouseMoved(MouseEvent e) {}
    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}

class Move {
    int fromX, fromY, toX, toY;
    Piece movedPiece, capturedPiece;

    public Move(int fromX, int fromY, int toX, int toY, Piece movedPiece, Piece capturedPiece) {
        this.fromX = fromX;
        this.fromY = fromY;
        this.toX = toX;
        this.toY = toY;
        this.movedPiece = movedPiece;
        this.capturedPiece = capturedPiece;
    }
}
