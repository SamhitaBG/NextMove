import sys
import chess
from joblib import load

# Load the trained model and vectorizer
model = load(r'C:\Users\Samhita\OneDrive\Desktop\imsodone\python\chess_model.joblib')  # Absolute path
  # Load the trained model
vectorizer = load(r'C:\Users\Samhita\OneDrive\Desktop\imsodone\python\chess_vectorizer.joblib')  # Absolute path
  # Load the vectorizer

# Get the moves sequence passed from Java
moves_sequence = sys.argv[1]  # This is the string passed from Java, e.g., "e2 e4 e7 e5 Ng1"

# Initialize the board
board = chess.Board()

# Step 1: Show all legal moves from the current position
legal_moves = [move.uci() for move in board.legal_moves]
print("Legal Moves:", legal_moves)

# Step 2: Prepare the input for prediction
# You might need to format this to match the way the model was trained
X_text = [moves_sequence]  # List of moves passed from Java
X = vectorizer.transform(X_text)  # Transform it with the same vectorizer used in training

# Predict the next move using the model
predicted_move = model.predict(X)[0]  # Predicted move as a string

# Output the predicted move back to Java
print(predicted_move)  # Java will capture this and use it
