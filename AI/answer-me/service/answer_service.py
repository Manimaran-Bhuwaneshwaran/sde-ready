from torch import Tensor

from utility.llm_utility import generate_ai_response
from utility.vector_utility import embed_data, deembed_data
from utility.persistence_utility import search_embeddings


def find_relevant_k(embedded_query) -> list[str]:
    fetched_data = search_embeddings(embedded_query)
    print(fetched_data)
    relevant_k = []
    for data in fetched_data:
        relevant_k.append(data.payload['data'])
    return relevant_k

def retrieve_relevant_documents(query: str) -> list[str]:
    embedded_query = embed_data(query)
    return find_relevant_k(embedded_query)

def generate_answer(question) -> str:
    context_str = retrieve_relevant_documents(question)
    return generate_ai_response(question, context_str)