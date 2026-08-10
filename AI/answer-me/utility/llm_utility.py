from groq import Groq
import os


# --- AI CLIENT INITIALIZATION ---
def get_groq_client(api_key: str):
    return Groq(api_key=api_key) if api_key else None


# --- AI AUTOMATION FUNCTIONS ---
def generate_ai_response(question, context_str) -> str:
    """Generates script and decides on a visualization template using Groq."""
    client = get_groq_client(os.environ.get("GROQ_API_KEY", "your-api-key-here"))
    if not client:
        raise EnvironmentError("Unable to connect to upstream AI service")

    system_prompt = (
        "You are a helpful customer service assistant. Answer the user's question "
        "using ONLY the provided pieces of context. If you do not know the answer "
        "based on the context, say 'I cannot find that information in our database.'\n\n"
        f"Context:\n{context_str}"
    )
    try:
        response = client.chat.completions.create(
            model='llama-3.3-70b-versatile',
            messages=[
                {"role": "system", "content": system_prompt},
                {"role": "user", "content": question}
            ],
            temperature=0.0  # Keep answers deterministic and strictly tied to context
        )
        text = response.choices[0].message.content
        print()
        print(text)
        return text
    except Exception:
        raise EnvironmentError("Error while generating AI response via Groq")
