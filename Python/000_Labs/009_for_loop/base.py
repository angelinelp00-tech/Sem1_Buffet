length = int(input("Enter the line length (whole numbers only): "))
direction = input("Do you want a horizontal (__) or vertical (|) line? Enter here: ")

if (direction == "horizontal"):
    for x in range(0,length):
        print("__", end="")
elif (direction == "vertical"):
    for x in range(0, length):
        print("|")
else:
    print("Please check your spelling. Your direction was invalid.")