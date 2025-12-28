# 数学计算演示

print("=== 数学函数演示 ===")
print()

# 最大公约数 (GCD)
def gcd(a, b):
    while b != 0:
        temp = b
        b = a % b
        a = temp
    return a

# 最小公倍数 (LCM)
def lcm(a, b):
    return (a * b) // gcd(a, b)

# 判断素数
def is_prime(n):
    if n < 2:
        return False
    if n == 2:
        return True
    if n % 2 == 0:
        return False
    
    i = 3
    while i * i <= n:
        if n % i == 0:
            return False
        i = i + 2
    return True

# 获取前n个素数
def get_primes(n):
    primes = []
    num = 2
    while len(primes) < n:
        if is_prime(num):
            primes.append(num)
        num = num + 1
    return primes

print("GCD(48, 18) =", gcd(48, 18))
print("LCM(12, 18) =", lcm(12, 18))
print()

print("前20个素数:")
print(get_primes(20))
print()

print("素数检测:")
test_nums = [2, 3, 4, 17, 20, 23, 100, 101]
for num in test_nums:
    if is_prime(num):
        print(num, "是素数")
    else:
        print(num, "不是素数")

print()
print("=== 数列计算 ===")
print()

# 斐波那契数列
def fibonacci_list(n):
    if n <= 0:
        return []
    if n == 1:
        return [0]
    
    fib = [0, 1]
    for i in range(2, n):
        fib.append(fib[i-1] + fib[i-2])
    return fib

# 等差数列求和
def arithmetic_sum(first, last, count):
    return (first + last) * count // 2

# 等比数列求和
def geometric_sum(first, ratio, count):
    if ratio == 1:
        return first * count
    return first * (1 - ratio ** count) / (1 - ratio)

print("斐波那契数列前15项:")
print(fibonacci_list(15))
print()

print("等差数列: 1 + 2 + 3 + ... + 100 =", arithmetic_sum(1, 100, 100))
print()

print("=== 统计计算 ===")
print()

# 平均值
def mean(numbers):
    total = 0
    for n in numbers:
        total = total + n
    return total / len(numbers)

# 中位数
def median(numbers):
    sorted_nums = []
    for n in numbers:
        sorted_nums.append(n)
    
    # 简单排序
    for i in range(len(sorted_nums)):
        for j in range(i + 1, len(sorted_nums)):
            if sorted_nums[i] > sorted_nums[j]:
                temp = sorted_nums[i]
                sorted_nums[i] = sorted_nums[j]
                sorted_nums[j] = temp
    
    n = len(sorted_nums)
    if n % 2 == 0:
        return (sorted_nums[n // 2 - 1] + sorted_nums[n // 2]) / 2
    else:
        return sorted_nums[n // 2]

# 方差
def variance(numbers):
    avg = mean(numbers)
    total = 0
    for n in numbers:
        diff = n - avg
        total = total + diff * diff
    return total / len(numbers)

# 标准差
def std_dev(numbers):
    var = variance(numbers)
    # 简单的平方根计算 (牛顿法)
    if var == 0:
        return 0
    
    x = var
    for i in range(10):
        x = (x + var / x) / 2
    return x

data = [10, 12, 15, 18, 20, 22, 25, 28, 30]
print("数据集:", data)
print("平均值:", mean(data))
print("中位数:", median(data))
print("方差:", variance(data))
print("标准差:", std_dev(data))

print()
print("=== 矩阵运算 ===")
print()

# 矩阵加法
def matrix_add(a, b):
    rows = len(a)
    cols = len(a[0])
    result = []
    
    for i in range(rows):
        row = []
        for j in range(cols):
            row.append(a[i][j] + b[i][j])
        result.append(row)
    
    return result

# 矩阵乘法
def matrix_multiply(a, b):
    rows_a = len(a)
    cols_a = len(a[0])
    cols_b = len(b[0])
    result = []
    
    for i in range(rows_a):
        row = []
        for j in range(cols_b):
            sum_val = 0
            for k in range(cols_a):
                sum_val = sum_val + a[i][k] * b[k][j]
            row.append(sum_val)
        result.append(row)
    
    return result

# 转置矩阵
def matrix_transpose(matrix):
    rows = len(matrix)
    cols = len(matrix[0])
    result = []
    
    for j in range(cols):
        row = []
        for i in range(rows):
            row.append(matrix[i][j])
        result.append(row)
    
    return result

# 打印矩阵
def print_matrix(matrix):
    for row in matrix:
        print(row)

m1 = [[1, 2], [3, 4]]
m2 = [[5, 6], [7, 8]]

print("矩阵 A:")
print_matrix(m1)
print()

print("矩阵 B:")
print_matrix(m2)
print()

print("A + B:")
print_matrix(matrix_add(m1, m2))
print()

print("A × B:")
print_matrix(matrix_multiply(m1, m2))
print()

print("A 的转置:")
print_matrix(matrix_transpose(m1))

print()
print("=== 组合数学 ===")
print()

# 阶乘
def factorial(n):
    if n <= 1:
        return 1
    result = 1
    for i in range(2, n + 1):
        result = result * i
    return result

# 排列数 P(n, r)
def permutation(n, r):
    if r > n:
        return 0
    return factorial(n) // factorial(n - r)

# 组合数 C(n, r)
def combination(n, r):
    if r > n:
        return 0
    return factorial(n) // (factorial(r) * factorial(n - r))

print("5! =", factorial(5))
print("P(5, 3) =", permutation(5, 3))
print("C(5, 3) =", combination(5, 3))
print()

print("帕斯卡三角形 (前8行):")
for n in range(8):
    row = []
    for r in range(n + 1):
        row.append(combination(n, r))
    print(row)
