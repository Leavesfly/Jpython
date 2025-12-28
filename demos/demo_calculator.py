# 计算器演示程序

print("=== 简易计算器 ===")
print("支持: +, -, *, /, %, **")
print()

def calculate(a, b, op):
    if op == "+":
        return a + b
    elif op == "-":
        return a - b
    elif op == "*":
        return a * b
    elif op == "/":
        if b == 0:
            return "错误: 除数不能为0"
        return a / b
    elif op == "%":
        return a % b
    elif op == "**":
        return a ** b
    else:
        return "未知运算符"

# 测试用例
tests = [
    (10, 5, "+"),
    (10, 5, "-"),
    (10, 5, "*"),
    (10, 5, "/"),
    (10, 3, "%"),
    (2, 8, "**")
]

for a, b, op in tests:
    result = calculate(a, b, op)
    print(str(a), op, str(b), "=", result)

print()
print("=== 高级计算 ===")

# 计算平均值
def average(numbers):
    total = 0
    for n in numbers:
        total = total + n
    return total / len(numbers)

scores = [85, 92, 78, 90, 88]
print("成绩:", scores)
print("平均分:", average(scores))

# 计算阶乘
def factorial(n):
    if n <= 1:
        return 1
    return n * factorial(n - 1)

print()
print("阶乘计算:")
for i in range(1, 8):
    print(str(i) + "! =", factorial(i))
