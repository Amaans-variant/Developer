import matplotlib.pyplot as plt
fruits = ['Apples','Mangoes','Banana','Garapes']
sales = [23,32,53,64]
plt.bar(fruits,sales)
plt.xlabel ('Fruits')
plt.ylabel('Sales', width = 0.2)
plt.show()