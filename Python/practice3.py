def deposit(balance, amount):
    balance += amount
    print(f"Amount Deposited: {amount}")
    return balance

def withdraw(balance, amount):
    if amount <= balance:
        balance -= amount
        print(f"You Withdrew: {amount}")
    else:
        print("Insufficient balance")
    return balance

def display(balance):
    print(f"Net Available Balance = {balance}")

# Example usage
balance = 0  # initial balance
balance = deposit(balance, float(input("Enter amount to be deposited: ")))
balance = withdraw(balance, float(input("Enter amount to be withdrawn: ")))
display(balance)
