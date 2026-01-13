import random

amount = int(input("How many numbers would you like? Please enter here: "))
list = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

print("Your numbers are: ", end="")
for amount in range (0,amount - 1):
    number = list[random.randrange(0,9)]
    print(number, end=", ")
number2 = list[random.randrange(0,9)]
print("and ", end="")
print(number2)