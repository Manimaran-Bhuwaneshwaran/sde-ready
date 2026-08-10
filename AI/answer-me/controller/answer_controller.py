import io

from docx import Document
from fastapi import FastAPI, File, HTTPException, UploadFile
from pypdf import PdfReader
from service.answer_service import generate_answer
from service.ingestion_service import ingest_data

# 1. Initialize FastAPI App
app = FastAPI(title="RAG Query Engine API", version="1.0")

# asking questions
@app.get("/ask/{query}")
def ask(query: str):
    return generate_answer(query)

# adding knowledge base
@app.post("/add")
async def ingest(file: UploadFile = File(...)):
    filename = file.filename.lower()
    contents = await file.read()

    # Process PDF files
    if filename.endswith(".pdf"):
        try:
            pdf_file = io.BytesIO(contents)
            reader = PdfReader(pdf_file)
            text = ""
            for page in reader.pages:
                extracted = page.extract_text()
                if extracted:
                    text += extracted + "\n"
            ingest_data(text.strip())
            return {"filename": file.filename, "content": text.strip()}
        except Exception as e:
            raise HTTPException(
                status_code=400, detail=f"Error parsing PDF: {str(e)}"
            )

    # Process DOCX files
    elif filename.endswith(".docx"):
        try:
            docx_file = io.BytesIO(contents)
            doc = Document(docx_file)
            text = "\n".join([p.text for p in doc.paragraphs if p.text])
            ingest_data(text.strip())
            return {"filename": file.filename, "content": text.strip()}
        except Exception as e:
            raise HTTPException(
                status_code=400, detail=f"Error parsing DOCX: {str(e)}"
            )

    else:
        raise HTTPException(
            status_code=400,
            detail="Unsupported file format. Please upload a .pdf or .docx file.",
        )