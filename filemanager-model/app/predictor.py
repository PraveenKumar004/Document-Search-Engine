import joblib
import numpy as np
from pathlib import Path


BASE_DIR = Path(__file__).resolve().parent.parent
ARTIFACTS_DIR = BASE_DIR / "artifacts"

model = joblib.load(ARTIFACTS_DIR / "model.joblib")
label_encoder = joblib.load(ARTIFACTS_DIR / "label_encoder.joblib")


def classify(text: str):

    probs = model.predict_proba([text])[0]
    top_index = np.argmax(probs)
    confidence = float(probs[top_index])

    # Confidence threshold
    if confidence < 0.10:
        return {
            "predicted_label": "unrecognized",
            "confidence": confidence
        }

    label = label_encoder.inverse_transform([top_index])[0]

    return {
        "predicted_label": label,
        "confidence": confidence
    }
