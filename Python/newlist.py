def print_unique_numbers(numbers):
    unique_numbers =[]
    for num in numbers:
        if num not in unique_numbers:

          unique_numbers.append(num)
        for num in unique_numbers:
                  print(num)

numbers_list = [1,2,3,2,4,4,5]
print_unique_numbers(numbers_list)