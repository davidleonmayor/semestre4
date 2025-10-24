def insert_int() -> int:
    while True:
        try:
            return int(input("Please, insert an integer: "))
        except ValueError:
            print("Isn't an integer number. Try again.")


# 1
def factorial(n: int):
    total = 1
    iterator = 1
    while iterator <= n:
        print(iterator)
        total *= iterator
        iterator += 1

    return total

# print(factorial(int(input("1 - number: "))))

# 2 - sum of even and odd numbers
def sum_even_and_odd(num: int):
    even, odd = 0, 0
    for n in range(num):
        if n % 2 == 0:
            even += 1
        else: 
            odd += 1
        
    print(f"even: {even}, odd: {odd}")

# sum_even_and_odd(int(input("2 - number: ")))

#3 - 
def number_is_pos_neg_even_odd():
    num = insert_int()
    if num > 0:
        if num % 2 == 0:
            print("even, positive")
        else: 
            print("odd, positive")
    else:
        if num % 2 == 0:
            print("even, negative")
        else: 
            print("odd, negative")

    
#number_is_pos_neg_even_odd()

def test4():
    num1 = insert_int()
    num2 = insert_int()

    if num1 > num2:
        print(f"{num1} is greater than {num2}")
    if condition:
        pass
    else:
        pass
#test4()

def test5():
    print(insert_int() + insert_int())

# test5()

def test6():
    while True:
        num = insert_int()
        if num <= 1:
            print("isn't prime number")
            condition = input("Do you want to try again? press enter to continue")
            if condition == "":
                continue
            else:
                break
        else:
            counter = 0 
            for i in range(num + 1):
                if i == 0 or i == 1:
                    continue

                if i % 2 == 0:
                    counter += 1
        
            if counter > 2:
                print("isn't prime number")
            else:
                print("is prime number")

            if input("Do you want to try again? press enter to continue") == "":
                continue
            else:
                break

#test6()

def test7():
    nums = []
    for i in range(5):
        nums.append(insert_int())

    reverse_list = []
    iterator = len(nums)
    last = len(nums) -1
    for _ in range(iterator):
        print(nums, reverse_list)
        reverse_list.append(nums[last])
        last -= 1
        nums.pop()
       
    print(reverse_list)

# test7()

def test8():
    init  = 0
    sec = 1
    for _ in range(20):
        print(init)
        total = init + sec
        init = sec
        sec = total
#test8()

def test9():
    positive_sum = 0
    negative_sum = 0
    positive = 0
    negative = 0
    enven_sum = 0
    odd_sum = 0
    even = 0
    odd = 0
    
    average = 0
    nums = []

    while True:
        num = insert_int()
        nums.append(num)
        if num > 0:
            positive_sum += num
            positive += 1
        else:
            negative_sum += num
            negative += 1

        if num % 2 == 0:
            enven_sum += num
            even += 1
        else:
            odd_sum += num
            odd += 1

        # average
        i = 0
        total_sum = 0
        while i < len(nums):
            total_sum += nums[i]
            i += 1
        
        average = total_sum / len(nums)
        print(f"average: {average}")


        print(f"positives: {positive} - quantity: {positive_sum}")
        print(f"negatives: {negative} - quantity: {negative_sum}")
        print(f"even: {even} - quantity: {enven_sum}")
        print(f"odd: {odd} - quantity: {odd_sum}")

        if input("Do you want to try again? press enter to continue") != "":
            break
#test9()

def test10():
    name = input("Name: ")
    age = int(input("Age: "))
    salary = int(input("Salary: "))

    if age < 16:
        print(f"you don't have the age to work")
    elif age >= 19 and age <= 50:
        print(f"salary: {salary} -> {salary + salary * 0.05} + 5%")
    elif age >= 51 and age <= 60:
        print(f"salary: {salary} -> {salary + salary * 0.1} + 10%")
    elif age >= 60:
        print(f"salary: {salary} -> {salary + salary * 0.15} + 15%")

#test10()

def seconc():
    prime = False
    num = insert_int()
    i = 2
    while(i < num):
        if num % i == 0:
            print("Not")
            break
        i += 1
seconc()

