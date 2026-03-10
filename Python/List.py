# l3 = [2,3,4,5,6]
# l4 = [2,3,4,6,"Hello"]
# #slicing
# print(l3[3:4],end=' ')
# #indexing
# print(l3[3])
# #concatenation
# print(l3+l4)
# #repetation
# print(l4*4)

# list compression
# l =[a**2 for a in range(1,11)]
# print(l)

# To check perfect square root
# import math
# def perfect_square(number):
#     square = math.isqrt(number)
#     if square*square == number:
#         return number
#     else:
#         return -1
# s=perfect_square(25)
# print(s)

#To print fibonaccie Series
# a=0
# b=1
# n = int(input("Enter the Number of terms: "))
# print(a,b,end=" ")
# while(n-2):
#     c=a+b
#     a=b
#     b=c
#     print(c,end=" ")
#     n-=1

#manipulating array
# import numpy as np
# a = np.array([3,4,5,6])
# print("Doubled each element of array ",a*2)

#Appending two array
# import numpy as np
# arr = np.array([2,3,4,5])
# arr2 = np.array([6,7,8])
# new = np.append(arr,arr2)
# print(arr)
# print(new)

# #Reversal of array
# import numpy as np
# arr = np.array([2,3,4,5,6,7])
# new = arr[ : :-1]
# print(arr)
# print(new)

#Intersection 
# import numpy as np
# a = np.array([1,2,3,4,5,6,7])
# b = np.array([3,2,4,5])
# c = np.intersect1d(a,b)
# print(c)

# Data Frame
# import pandas as pd
# data = {'Name':['John','Krish','Krishna'],'age':[20,30,40]}
# df = pd.DataFrame(data)
# print(df)

# # WAP to compare the element of two pandas series
# import pandas as pd
# series1 = pd.Series({2,3,4,5,6,3})
# series2 = pd.Series({2,3,3,5,5,2})
# comparsion = series1==series2

#Entry using TKinter package
from tkinter import*
root =Tk()
Label(root,text = 'First Name').grid(row=0)
Label(root,text = 'Last Name').grid(row=1)
e1 = Entry(root)
e2 = Entry(root)
e1.grid(row = 0,column = 1)
e2.grid(row = 0,column = 2)
mainloop()