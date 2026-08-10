from utility.persistence_utility import persist_embeddings
from utility.vector_utility import embed_data, semantic_chunking


def ingest_data(data: str) -> str:
    return persist_embeddings(embed_data(data), data)

def chunk_data(data: str) -> list[str]:
    return data.split("\n")
