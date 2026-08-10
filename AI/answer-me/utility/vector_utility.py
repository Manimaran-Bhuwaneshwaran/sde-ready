from sentence_transformers import SentenceTransformer
import re

# 1. Load a lightweight, high-quality embedding model
model = SentenceTransformer("all-MiniLM-L6-v2", truncate_dim=384)

def embed_data(data: str):
    return model.encode(data).tolist()

def deembed_data(data: str) -> str:
    return model.decode(data)




def semantic_chunking(text, similarity_threshold=0.6, model_name='all-MiniLM-L6-v2'):
    # Initialize the transformer model
    model = SentenceTransformer(model_name)

    # 1. Split text into sentences (using a regex boundary splitter)
    sentences = re.split(r'(?<=[.!?])\s+', text.strip())
    if not sentences:
        return []

    # 2. Generate embeddings for all sentences
    embeddings = model.encode(sentences, convert_to_tensor=True)

    # Normalize embeddings to calculate cosine similarity via dot product
    embeddings = embeddings / embeddings.norm(dim=-1, keepdim=True)

    # 3. Calculate cosine similarities between consecutive sentences
    similarities = []
    for i in range(len(embeddings) - 1):
        sim = float(embeddings[i] @ embeddings[i + 1])
        similarities.append(sim)

    # 4. Group sentences into chunks based on threshold
    chunks = []
    current_chunk = [sentences[0]]

    for i, sim in enumerate(similarities):
        if sim < similarity_threshold:
            # Cut detected: finalize current chunk and start a new one
            chunks.append(" ".join(current_chunk))
            current_chunk = [sentences[i + 1]]
        else:
            # High similarity: keep grouping
            current_chunk.append(sentences[i + 1])

    # Append the last remaining chunk
    if current_chunk:
        chunks.append(" ".join(current_chunk))

    return chunks

# Example usage with your large string:
# my_large_string = "..."
# chunks = semantic_chunking(my_large_string, similarity_threshold=0.6)
