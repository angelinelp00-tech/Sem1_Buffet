symbol = input("Enter the symbol you would like to use for your box: ")
length = int(input("Now enter the length: "))
width = int(input("And the width: "))

for x in range(0, width):
    for x in range(0,length):
        print("  " + symbol, end="")
    print()