#Run "pip install yfinance" in a terminal

import yfinance as yf

name = int(input("Please enter a number 0-9: "))
nameList = ["GOOGL", "COST", "TGT", "BA", "WIX", "NOK", "TSLA", "AMZN", "SOFI", "F", "UBER", "M"]

stock = yf.Ticker(nameList[name])
current_price = stock.history(period="1d")["Close"][0]
info = stock.info
print(info["longName"])
print(info["website"])
print(nameList[name] + "Current Price:", current_price)

