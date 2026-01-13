#-------------Methods-------------
# This method should return the largest of 3 integers
def largestOfThree(x, y, z):
    if (x > y) and (x > z):
        ans = x
        return x
    elif (y > x) and (y > z):
        ans = y
        return y
    elif (z > x) and (z > y):
        ans = z
        return z

# This method should combine all the words in the list into a sentence with spaces between
def formSentence(wordList):
    sent = ""
    for word in wordList:
        sent = sent + word + " "
    return sent

# This method should combine all the words in the list in reverse into a sentence with spaces between
def reverseSentence(wordList):
    sent = ""
    for word in wordList:
        sent = word + " " + sent
    return sent

#--------------Code--------------
x = int(input("Enter a number: "))
y = int(input("Enter another number: "))
z = int(input("Enter another number: "))

ans = largestOfThree(x, y, z)
print("The largest of the three numbers is " + str(ans) + ".")
print()

words = ["This", "will", "become", "the", "coolest", "sentence", "yahoo"]
sentence = formSentence(words)
print(sentence)

print()
print("The same sentence backwards!")
sentence = reverseSentence(words)
print(sentence)