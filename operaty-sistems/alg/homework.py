def insert_int() -> int:
    while True:
        try:
            numero = int(input("Please, insert an integer: "))
            return numero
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

test5()

def test6():
    pass
test6()
