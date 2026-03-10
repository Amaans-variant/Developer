while(choice ==1){
x = int(input("Enter the First Number : "))
y = int(input("Enter the Second Nubmer : "))
z = input("Enter Any Signs for the Operation")
if z=="+":
    print("Sum = ",x+y)
elif z=="-":
    print("Subtraction = ",x-y)
elif z=="/":
    print("Division = ",x/y)
elif z=="*":
    print("Multiplication = ",x*y)
elif z=="%":
    print("Remainder = ",x%y)
else :
    print("Invalid Input")

choice =int(input("Enter 1 to Calculate again: "))
}