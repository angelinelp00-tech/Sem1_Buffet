year = int(input("Enter the year here to check if it's a leap year: "))

if (year % 400 == 0):
    print(str(year) + " is not a leap year.")
elif (year % 4 == 0):
    print(str(year) + " is a leap year.")
else:
    print(str(year) + " is not a leap year.")