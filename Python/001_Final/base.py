# Type "pip install sklearn" into the terminal
import json
import random
import joblib
from datetime import datetime
import requests

model  = joblib.load("./Buffet_Poole26/Python/001_Final/intents.pkl")

with open("./Buffet_Poole26/Python/001_Final/intents.json") as file:
    data = json.load(file)["intents"]
    
def get_response(tag):
    responses = []
    for intent in data:
        if intent["tag"] == tag:
            responses = intent
            break
    response = random.choice(responses["responses"])
    return response

print("Welcome to Bob, the AI bot about random stuff.")
print("Give Bob a topic to learn about it!")
print("Please type 'exit' if you would end the sim.")

while True:
    user_input = input("You: ")
    
    if user_input.lower() == "exit":
        print("Bob: Good Bye!")
        break
  
    predicted_tag = model.predict([user_input])[0]
    response = get_response(predicted_tag)
    
    print("Bob: " + response)
