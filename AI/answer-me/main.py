import uvicorn

from controller import answer_controller

if __name__ == "__main__":
    uvicorn.run(answer_controller.app, host="127.0.0.1", port=8080)