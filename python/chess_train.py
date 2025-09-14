import pandas as pd
from sklearn.feature_extraction.text import CountVectorizer
from sklearn.tree import DecisionTreeClassifier
from joblib import dump

# Load dataset
df = pd.read_csv('games.csv').head(5000)  # Limit to the first 5000 rows
print("✅ CSV loaded:", len(df), "games")

# Filter: Remove missing or very short games
df = df[df['moves'].notna() & (df['moves'].str.split().str.len() > 5)]

X_text = []
y_move = []

for moves in df['moves']:
    move_list = moves.split()
    for i in range(3, len(move_list) - 1):  # Use moves up to the second last move
        X_text.append(" ".join(move_list[:i]))  # Moves before prediction
        y_move.append(move_list[i])             # Next move to predict

# Convert text to features (use only unigrams and limit features)
vectorizer = CountVectorizer(ngram_range=(1, 1), max_features=1000)  # Use unigrams and limit features
X = vectorizer.fit_transform(X_text)

# Train model (with depth limitation)
model = DecisionTreeClassifier(max_depth=10)  # Limit tree depth to speed up training
model.fit(X, y_move)

# Save model and vectorizer
dump(model, "chess_model.joblib")
dump(vectorizer, "chess_vectorizer.joblib")

print("✅ Model training complete and saved!")
