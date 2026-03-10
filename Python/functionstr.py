def string(input):
    vowels ="aeiouAEIOU"
    for char in input:
        if char in vowels:
             print(f"{char}:vowel")
        else:
             print(f"{char}:consonent")

input=print("Enter the Input")
print(string)