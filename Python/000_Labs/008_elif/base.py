x = int(input("Enter your first number: "))
y = int(input("Enter your second number: "))
z = input("What is your operator? (ex: multiply, divide, add, subtract): ")
print("--------------------------------------------------------------------------------")
if (z == "multiply"):
    print(str(x) + " * " + str(y) + " = " + str(x * y))
elif (z == "divide"):
    print(str(x) + " / " + str(y) + " = " + str(x/y))
elif (z == "add"):
    print(str(x) + " + " + str(y) + " = " + str(x + y))
elif (z == "subtract"):
    print(str(x) + " - " + str(y) + " = " + str(x - y))
else:
    print("Sorry, but your operator is invalid. Please check your spelling.")