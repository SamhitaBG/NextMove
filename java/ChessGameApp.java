import javax.swing.*;
import java.awt.*;

public class ChessGameApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Smart Chess");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());
            frame.setResizable(false);  // Disable resizing for a clean fixed layout

            Board chessBoard = new Board();  // 512x512 panel
            frame.add(chessBoard, BorderLayout.CENTER);  // Center board

            // Buttons panel
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
            JButton resetButton = new JButton("Reset");
            JButton undoButton = new JButton("Undo");
            JButton logsButton = new JButton("Show Logs");

            // Button actions
            resetButton.addActionListener(e -> chessBoard.resetBoard());
            undoButton.addActionListener(e -> chessBoard.undoMove());
            logsButton.addActionListener(e -> chessBoard.showMoveLogPopup());

            // Add buttons to panel
            buttonPanel.add(resetButton);
            buttonPanel.add(undoButton);
            buttonPanel.add(logsButton);

            // Add buttons to the frame
            frame.add(buttonPanel, BorderLayout.SOUTH);

            frame.pack();  // Sizes frame to fit preferred sizes of components
            frame.setLocationRelativeTo(null);  // Center the window on screen
            frame.setVisible(true);
        });
    }
}
