import os

while True:
    print("\n---- File Handling Menu ----")
    print("1. Write to File")
    print("2. Read File")
    print("3. Append to File")
    print("4. Delete File")
    print("5. Exit")
    
    choice = input("Enter your choice (1-5): ")
    
    if choice == "1":
        text = input("Enter text to write into the file: ")
        with open("data.txt", "w") as file:
            file.write(text)
        print("Text has been written to the file.")
    
    elif choice == "2":
        try:
            with open("data.txt", "r") as file:
                content = file.read()
                print("File content:")
                print(content)
        except FileNotFoundError:
            print("File not found.")
    
    elif choice == "3":
        text = input("Enter text to append to the file: ")
        with open("data.txt", "a") as file:
            file.write(text)
        print("Text has been added to the file.")
    
    elif choice == "4":
        try:
            os.remove("data.txt")
            print("File deleted successfully.")
        except FileNotFoundError:
            print("File not found.")
    
    elif choice == "5":
        print("Goodbye!")
        break
    
    else:
        print("Please enter a valid choice between 1 and 5.")
