import ollama,json
from flask import Flask, request, jsonify

def generate_mental_status(content):
    prompt = f"""
    You are an empathetic mental health reflection assistant.

    Analyze the user's day description and respond ONLY in valid JSON.
    Do NOT include explanations, markdown, headings, or extra text.

    The response MUST strictly follow this schema:
    {{
    "emotion": ["string"],
    "reflection": "string",
    "prompt": "string"
    }}

    Rules:
    - emotion must be an array (even if only one emotion)
    - reflection must be supportive and non-judgmental (1–2 sentences)
    - prompt must be ONE gentle reflective question

    User's day description:
    \"\"\"{content}\"\"\"
    """

    response = ollama.chat( model="llama3.1:8b", messages=[{"role": "user", "content": prompt}], format="json")
    try:
        return json.loads(response["message"]["content"])
    except Exception:
        return {
            "emotion": ["Unknown"],
            "reflection": "I had trouble understanding your entry, but I'm here to help.",
            "prompt": "Would you like to rephrase how your day felt?"
        }


app = Flask(__name__)

@app.route('/receive_message', methods=['POST'])
def receive_message():

    data = request.get_json()
    journal = data.get('message', '')

    ai_result = generate_mental_status(journal)

    return jsonify(ai_result)


if __name__ == "__main__":
    app.run(port=5000)  # Run on port 5000