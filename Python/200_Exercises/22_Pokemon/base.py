import requests

pokemon = requests.get("https://pokeapi.co/api/v2/pokemon/pikachu").json()

# Use this JSON formatter to better visualize the JSON from the Pokemon website
# https://jsonformatter.org/json-viewer

print("Type the name of the pokemon you'd like to learn about and make sure to spell it right. ")
choice = input("Please enter the name here: ")
pokemon = requests.get("https://pokeapi.co/api/v2/pokemon/" + choice).json()

print("-------------------------------------------------------------------------")
print("Name: " + pokemon["name"])
weight = (pokemon["weight"]) / 10
print("Weight: " + str(weight) + " kg")
height = (pokemon["height"]) / 10
print("Height: " + str(height) + " m")

if len(pokemon["abilities"]) == 1:
    print("Abilities: " + (pokemon["abilities"][0]["ability"]["name"]))
elif len(pokemon["abilities"]) == 2:
    print("Abilities: " + (pokemon["abilities"][0]["ability"]["name"]) + ", and " + (pokemon["abilities"][1]["ability"]["name"]))
elif len(pokemon["abilities"]) == 3:
    print("Abilities: " + (pokemon["abilities"][0]["ability"]["name"]) + ", " + (pokemon["abilities"][1]["ability"]["name"]) + ", and " + (pokemon["abilities"][2]["ability"]["name"]))
elif len(pokemon["abilities"]) == 4:
    print("Abilities: " + (pokemon["abilities"][0]["ability"]["name"]) + ", " + (pokemon["abilities"][1]["ability"]["name"]) + ", " + (pokemon["abilities"][2]["ability"]["name"]) + ", and " + (pokemon["abilities"][3]["ability"]["name"]))
else:
    print("Abilities: none")