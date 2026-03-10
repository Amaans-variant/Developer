
def deposite(balance,amount):
    balance+=amount
    print("The New Balance is: ",balance)
    return balance
a=0

def Withdrawal(amount,balance):
    if amount<=balance:
        balance=balance-amount
        print("New Balance  : ",balance)
        a = balance
    else:
        print("Insufficient balance")
        return balance
    

balance = 0
balance=float(input("Enter the current : "))
amount=float(input("Enter the amount to be deposited : "))
W=deposite(balance,amount)
print(W)
withdraw=float(input("Enter the Withdrawal Amount"))
Withdrawal(a , withdraw)

