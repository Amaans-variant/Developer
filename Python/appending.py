# f = open("new.txt" , "w")
# print(f.name)
# print(f.mode)
# print(f.readable())
# print(f.writable())
# print(f.closed)
# f.close()
# print(f.closed)


# f.write("This is  a new text file\n")
# f.write("This is the first para of this text file\n")


# f = open("new.txt" , "a")
# f.write("We are appending something into this file..........\n")
# f.write("We are appending something into this file..........\n")



# f = open("new.txt" , "r")
# print(f.read())
# print(f.read(20))
# print(f.readlines())
# print(f.readlines(20))



# for deletionn of file
# import os
# os.remove("new.txt")


#It don't require to close the file 
# with open("test.txt","w") as f:
#     f.write("Welcome\n")
#     print(f.tell())
#     f.write("to\n")
#     f.write("Python\n")
# print("Is File Closed", f.closed)

data = "Python language is Excellent"
f = open("abc.txt", "w")
f.write(data)
with open ("abc.txt","r+") as f:
    text = f.read()
    print(text)
    print("The Current Cursor Position: ", f.tell())
    f.seek(34)
    print("The Current Cursor Position: ", f.tell())
    f.write("Britania Bisket")
    f.seek(5)
    text=f.read()
    print("Data After Modification:")
    print (text)