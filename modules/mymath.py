# mymath.py - 自定义数学模块
def add(a, b):
    return a + b

def multiply(a, b):
    return a * b

def factorial(n):
    if n <= 1:
        return 1
    return n * factorial(n - 1)

PI = 3.14159

print("mymath module loaded from:", __file__)
