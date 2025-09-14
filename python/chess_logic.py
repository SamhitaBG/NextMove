import chess
from joblib import load

# Load the chess model and vectorizer
model = load('python/chess_model.joblib')  # Path to your trained model
vectorizer = load('python/chess_vectorizer.joblib')  # Path to your vectorizer

# Initialize the chess board
board = chess.Board()

# Example: a list of moves that happened so far (you can replace this with actual game moves)
moves_sequence = "e2 e4 e7 e5 Ng1"

# Step 1: Show all legal (logical) moves from the current position
legal_moves = [move.uci() for move in board.legal_moves]
print("Legal Moves: ", legal_moves)

# Step 2: Predict the next move using the trained model
X_text = [moves_sequence]  # Prepare the moves as input
X = vectorizer.transform(X_text)  # Transform using vectorizer

# Predict the next move
predicted_move = model.predict(X)[0]
print(f"Predicted Next Move: {predicted_move}")

# Apply the predicted move to the board and show the updated board
board.push(chess.Move.from_uci(predicted_move))
print("Board after predicted move:")
print(board)
