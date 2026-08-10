import requests

url = "http://127.0.0.1:8080/add"

payload = {}
files=[
  ('file',('Artificial Intelligence.pdf',open('/C:/Users/Akila Manimaran/Downloads/Artificial Intelligence.pdf','rb'),'application/pdf'))
]
headers = {}

response = requests.request("POST", url, headers=headers, data=payload, files=files)

print(response.text)
