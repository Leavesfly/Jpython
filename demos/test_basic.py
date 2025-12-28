# 测试基本功能
print("Hello, JPython!")

# 测试变量和运算
x = 10
y = 20
print("x =", x)
print("y =", y)
print("x + y =", x + y)
print("x * y =", x * y)

# 测试字符串
name = "World"
greeting = "Hello, " + name
print(greeting)

# 测试列表
numbers = [1, 2, 3, 4, 5]
print("numbers =", numbers)
print("len(numbers) =", len(numbers))
print("numbers[0] =", numbers[0])

# 测试函数
def fibonacci(n):
    if n <= 1:
        return n
    return fibonacci(n - 1) + fibonacci(n - 2)

print("Fibonacci numbers:")
for i in range(10):
    print("fib(" + str(i) + ") =", fibonacci(i))

# 测试条件语句
def check_number(n):
    if n > 0:
        print(n, "is positive")
    elif n < 0:
        print(n, "is negative")
    else:
        print(n, "is zero")

check_number(5)
check_number(-3)
check_number(0)

# 测试while循环
print("Counting down:")
count = 5
while count > 0:
    print(count)
    count = count - 1
print("Blastoff!")

print("All tests passed!")
