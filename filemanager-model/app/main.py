from fastapi import FastAPI
from pydantic import BaseModel
from app.predictor import classify

app = FastAPI(title="Document Classification API")


class DocumentRequest(BaseModel):
    text: str


@app.post("/predict")
def predict(request: DocumentRequest):
    return classify(request.text)
