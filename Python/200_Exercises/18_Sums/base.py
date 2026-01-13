num = int(input("Please enter a whole number: "))
total = 0
num3 = 0
for num2 in range(0,num - 1):
    print(1 + num2, end=" + ")
    num3 = 1 + num2
    total = total + num3
print(str(num) + " = " , end="")
total = total + num
print(total)
print(num3)
