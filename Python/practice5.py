#Exception Handling
# a=input("A = ")
# b=input("B = ")
# try:
#    print(int(a)+int(b))
# except:
    # print("Invalid Input")


# try:
    # x=int(input("Enter First number: "))
    # y=int(input("Enter Second Number: "))
    # print(x/y)
# except ZeroDivisionError:
    # print("Can't Divide with Zero")
# except ValueError:
    # print("Please provide int value only")

try:
    print("Try Block")
except:
    print("except block")
finally:
    print("Finally Block")