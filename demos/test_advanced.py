# 测试高级特性

# 1. Lambda表达式
print("=== Lambda表达式 ===")
add = lambda x, y: x + y
print("lambda add(3, 5):", add(3, 5))

square = lambda x: x * x
print("lambda square(4):", square(4))

numbers = [1, 2, 3, 4, 5]
squared = []
for n in numbers:
    squared.append((lambda x: x * x)(n))
print("Squared:", squared)

# 2. 列表推导式
print("\n=== 列表推导式 ===")
squares = [x * x for x in range(10)]
print("Squares 0-9:", squares)

evens = [x for x in range(20) if x % 2 == 0]
print("Evens 0-19:", evens)

doubles = [x * 2 for x in [1, 2, 3, 4, 5]]
print("Doubles:", doubles)

# 3. 多重赋值
print("\n=== 多重赋值 ===")
a, b = 10, 20
print("a, b =", a, b)

x, y, z = [1, 2, 3]
print("x, y, z =", x, y, z)

# 4. 字符串格式化
print("\n=== 字符串格式化 ===")
name = "Alice"
age = 25
msg = "Hello {}, you are {} years old".format(name, age)
print(msg)

template = "Result: {}".format(42)
print(template)

# 5. 异常处理
print("\n=== 异常处理 ===")
try:
    x = 10 / 0
except:
    print("Caught division by zero!")

try:
    result = 10 / 2
    print("Result:", result)
except:
    print("This should not print")
finally:
    print("Finally block executed")

# 6. 切片操作
print("\n=== 切片操作 ===")
list1 = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9]
print("Original list:", list1)
print("list1[2:5]:", list1[2:5])
print("list1[:3]:", list1[:3])
print("list1[5:]:", list1[5:])
print("list1[::2]:", list1[::2])
print("list1[1:8:2]:", list1[1:8:2])

text = "Hello World"
print("\nOriginal string:", text)
print("text[0:5]:", text[0:5])
print("text[6:]:", text[6:])
print("text[::2]:", text[::2])

print("\n=== 测试完成 ===")
