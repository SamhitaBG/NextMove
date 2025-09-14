

import java.io.*;
import java.util.*;

public class MoveLogger {
    
    private static final String MOVE_LOG_FILE = "move_log.txt"; // Log file where moves will be saved
    
    // Method to log each move
    public static void logMove(String move, String playerColor) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(MOVE_LOG_FILE, true))) {
            String logEntry = "Player: " + playerColor + ", Move: " + move + "\n";
            writer.write(logEntry);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Method to get the move history
    public static List<String> getMoveHistory() {
        List<String> history = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(MOVE_LOG_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                history.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return history;
    }
}
