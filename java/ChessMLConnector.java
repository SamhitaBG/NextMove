/*import java.io.*;
import org.apache.commons.exec.*;

public class ChessMLConnector {

    private static final String PYTHON_SCRIPT_PATH = "python/chess_predictor.py"; // Path to your Python script

    // Method to get the predicted move from the Python model
    public static String getPredictedMove(String movesSequence) {
        try {
            // Prepare the command to execute the Python script
            CommandLine cmdLine = new CommandLine("python3");
            cmdLine.addArgument(PYTHON_SCRIPT_PATH);
            cmdLine.addArgument(movesSequence, false); // Allow spaces in the argument

            // Capture the output of the script
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            PumpStreamHandler streamHandler = new PumpStreamHandler(outputStream);

            Executor executor = new DefaultExecutor();
            executor.setStreamHandler(streamHandler);

            // Execute the script synchronously
            executor.execute(cmdLine);

            // Get and return the output as a string
            return outputStream.toString().trim();

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Test the method independently
    public static void main(String[] args) {
        String movesSequence = "e2 e4 e7 e5 Ng1";  // Sample moves
        String predictedMove = getPredictedMove(movesSequence);

        if (predictedMove != null) {
            System.out.println("Predicted Next Move: " + predictedMove);
        } else {
            System.out.println("Error in predicting the next move.");
        }
    }
}*/
