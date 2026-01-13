#str = "chicken"

# A String variable can be made upper or lower case given the following methods
#str = str.lower()
#str = str.upper()
# These commands turn the entire String to upper or lower case and stores it back in str

# The following loop goes through each letter in str one by one. 
# char becomes each letter for each loop!
#for char in str:
    #print(char)



word = input("Please type in a word or sentence here (NO NUMBERS): ")

x = 1
for word2 in word:
    if(x % 2 == 1):
        word2 = word2.lower()
        print(word2 , end="")
    elif(x % 2 == 0):
        word2 = word2.upper()
        print(word2, end="")
    x = x + 1