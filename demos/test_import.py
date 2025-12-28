# test_import.py
import math

print("math.pi =", math.pi)
print("math.e =", math.e)
print("math.sqrt(16) =", math.sqrt(16))
print("math.pow(2, 10) =", math.pow(2, 10))

from math import sin, cos
print("sin(0) =", sin(0))
print("cos(0) =", cos(0))

import sys
print("Python version:", sys.version)
print("Platform:", sys.platform)

import random as rand
print("Random number:", rand.random())
print("Random int:", rand.randint(1, 100))

numbers = [1, 2, 3, 4, 5]
print("Random choice:", rand.choice(numbers))
