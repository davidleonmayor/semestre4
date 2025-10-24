import time as tm
import math 
start = tm.time()
def is_prime(num: int):
    count = 0

    for i in range(2, math.sqrt(num)):
        if num % i == 0:
            count += 1

    if count == 0:
        print(f"num: {num} is prime")
    else:
        print(f"{num} isn't prime")

a, b, c = 1, 1, 0
for i in range(3, 40):
    c = a + b
    a = b
    b = c
    is_prime(c)

end = tm.time()
print(f"time: {(end - start)} s")
