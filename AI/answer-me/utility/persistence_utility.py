import time

import qdrant_client
from qdrant_client.models import Distance, VectorParams
from qdrant_client.models import PointStruct
from torch import Tensor

# Connects to your local Docker container
client = qdrant_client.QdrantClient(url="http://localhost:6333")

collection_name="my_collection"
# Check existence before attempting creation
if not client.collection_exists(collection_name=collection_name):
    client.create_collection(
        collection_name=collection_name,
        vectors_config=VectorParams(size=384, distance=Distance.COSINE),
    )
    print(f"Collection '{collection_name}' created successfully.")
else:
    print(f"Collection '{collection_name}' already exists. Skipping.")


def get_auto_id():
    return time.time_ns()


def persist_embeddings(embedded_data, original_data) -> str:
    auto_id = get_auto_id()
    client.upsert(
        collection_name="my_collection",
        points=[PointStruct(
                id=auto_id,
                vector=embedded_data,
                payload={"data": original_data, "index_ref": auto_id}
            )]
    )

def search_embeddings(embedded_query) :
    return client.query_points(
        collection_name="my_collection",
        query=embedded_query,
        limit=5  # Return 5 closest points
    ).points