#!/usr/bin/env python3
import time

num = int(input("num: "))
prime = True

i = 2
while prime:
    print(num % i )
    if num % i == 0:
        prime = False
        break
    
    i += 1


