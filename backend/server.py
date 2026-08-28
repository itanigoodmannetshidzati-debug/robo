import os
from flask import Flask, request, jsonify
from openai import OpenAI

app=Flask(__name__)
client=OpenAI(api_key=os.environ["OPENAI_API_KEY"])

@app.post("/ai")
def ai():
    data=request.get_json(force=True)
    question=data.get("question","")
    context=data.get("context","")
    response=client.responses.create(
        model="gpt-5.6-luna",
        input=f"You are the AI assistant for a trading EA. Be clear and conservative.\nEA CONTEXT:\n{context}\nUSER:\n{question}"
    )
    return jsonify({"answer":response.output_text})

@app.get("/health")
def health():
    return jsonify({"ok":True})

if __name__=="__main__":
    app.run(host="0.0.0.0",port=int(os.getenv("PORT","8080")))
