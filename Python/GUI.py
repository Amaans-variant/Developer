# from tkinter import *
# root = Tk()
# root.title("MY APP")
# root.geometry("300x200")
# label=Label(root,text="Welcome Kunal")
# label.pack()
# root.mainloop()

from tkinter import *
root =Tk()
name = Entry(root)
name.pack()
# Tabnine|Edit|Test|Explain|Document|Ask
def show():
    print("You typed: ", name.get()) 

Button(root, text="Submit",command=show).pack()
root.mainloop()

# from tkinter import *
# root = Tk()
# def add():
#     result.config(text="Result: " +str(int(n1.get())+int(n2.get())))

# n1=Entry(root)
# n2=Entry(root)
# n1.pack()
# n2.pack()
# Button(root,text="Add",command=add).pack()
# result=Label(root,text="")
# result.pack()
# root.mainloop()

# from tkinter import *

# root = Tk()

# def only_numbers(char):
#     return char.isdigit() or char == ""

# validate_cmd = root.register(only_numbers)

# def add():
#     if n1.get() == "" or n2.get() == "":
#         result.config(text="Please enter numbers")
#         return
#     result.config(text="Result: " + str(int(n1.get()) + int(n2.get())))

# n1 = Entry(root, validate="key", validatecommand=(validate_cmd, "%S"))
# n2 = Entry(root, validate="key", validatecommand=(validate_cmd, "%S"))

# n1.insert(0, "Enter first number")
# n2.insert(0, "Enter second number")

# def clear_placeholder(event):
#     if event.widget.get().startswith("Enter"):
#         event.widget.delete(0, END)

# n1.bind("<FocusIn>", clear_placeholder)
# n2.bind("<FocusIn>", clear_placeholder)

# n1.pack()
# n2.pack()
# Button(root, text="Add", command=add).pack()
# result = Label(root, text="")
# result.pack()

# root.mainloop()
