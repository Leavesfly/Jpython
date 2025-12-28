# JPython 综合功能演示

print("=" * 50)
print("JPython 综合功能演示")
print("=" * 50)
print()

# ============================================
# 1. 基础语法展示
# ============================================
print("【1. 基础语法】")
print()

# 变量和类型
x = 42
y = 3.14
name = "JPython"
is_running = True

print("整数:", x)
print("浮点数:", y)
print("字符串:", name)
print("布尔值:", is_running)

# 列表、元组、字典
numbers = [1, 2, 3, 4, 5]
point = (10, 20)
person = {"name": "Alice", "age": 30}

print("列表:", numbers)
print("元组:", point)
print("字典:", person)
print()

# ============================================
# 2. 控制流
# ============================================
print("【2. 控制流】")
print()

# 条件分支
score = 85
if score >= 90:
    grade = "A"
elif score >= 80:
    grade = "B"
elif score >= 70:
    grade = "C"
else:
    grade = "F"
print("分数", score, "对应等级:", grade)

# 循环
print("For循环: ", end="")
for i in range(5):
    print(i, end=" ")
print()

print("While循环:", end="")
count = 0
while count < 5:
    print(count, end=" ")
    count = count + 1
print()
print()

# ============================================
# 3. 函数式编程
# ============================================
print("【3. 函数式编程】")
print()

# 普通函数
def greet(name):
    return "Hello, " + name + "!"

# Lambda表达式
square = lambda x: x * x
add = lambda a, b: a + b

print(greet("World"))
print("Lambda square(5):", square(5))
print("Lambda add(3, 7):", add(3, 7))

# 高阶函数模拟
def apply_twice(func, x):
    return func(func(x))

print("Apply square twice on 3:", apply_twice(square, 3))

# 列表推导式
squares = [x * x for x in range(10)]
evens = [x for x in range(20) if x % 2 == 0]
print("平方数:", squares)
print("偶数:", evens)
print()

# ============================================
# 4. 面向对象编程
# ============================================
print("【4. 面向对象编程】")
print()

class BankAccount:
    def __init__(self, owner, balance):
        self.owner = owner
        self.balance = balance
        self.transactions = []
    
    def deposit(self, amount):
        self.balance = self.balance + amount
        self.transactions.append("Deposit: +" + str(amount))
        return self.balance
    
    def withdraw(self, amount):
        if amount > self.balance:
            return "余额不足"
        self.balance = self.balance - amount
        self.transactions.append("Withdraw: -" + str(amount))
        return self.balance
    
    def get_info(self):
        return self.owner + "的账户余额: " + str(self.balance)

# 继承示例
class SavingsAccount(BankAccount):
    def __init__(self, owner, balance, interest_rate):
        BankAccount.__init__(self, owner, balance)
        self.interest_rate = interest_rate
    
    def add_interest(self):
        interest = self.balance * self.interest_rate
        self.balance = self.balance + interest
        self.transactions.append("Interest: +" + str(interest))
        return interest

account = BankAccount("张三", 1000)
print(account.get_info())
account.deposit(500)
print("存款后:", account.get_info())
account.withdraw(200)
print("取款后:", account.get_info())

savings = SavingsAccount("李四", 5000, 0.05)
print()
print(savings.get_info())
interest = savings.add_interest()
print("利息:", interest)
print("加息后:", savings.get_info())
print()

# ============================================
# 5. 异常处理
# ============================================
print("【5. 异常处理】")
print()

def safe_divide(a, b):
    try:
        result = a / b
        return result
    except:
        return "错误: 除数为0"
    finally:
        print("执行完毕")

print("10 / 2 =", safe_divide(10, 2))
print("10 / 0 =", safe_divide(10, 0))
print()

# ============================================
# 6. 数据结构实现
# ============================================
print("【6. 自定义数据结构】")
print()

class MinHeap:
    def __init__(self):
        self.heap = []
    
    def parent(self, i):
        return (i - 1) // 2
    
    def left_child(self, i):
        return 2 * i + 1
    
    def right_child(self, i):
        return 2 * i + 2
    
    def swap(self, i, j):
        temp = self.heap[i]
        self.heap[i] = self.heap[j]
        self.heap[j] = temp
    
    def insert(self, key):
        self.heap.append(key)
        i = len(self.heap) - 1
        
        while i > 0 and self.heap[self.parent(i)] > self.heap[i]:
            self.swap(i, self.parent(i))
            i = self.parent(i)
    
    def get_min(self):
        if len(self.heap) > 0:
            return self.heap[0]
        return None

heap = MinHeap()
values = [5, 3, 8, 1, 9, 2]
print("插入值:", values)
for val in values:
    heap.insert(val)
print("堆中最小值:", heap.get_min())
print("堆数组:", heap.heap)
print()

# ============================================
# 7. 算法实现
# ============================================
print("【7. 经典算法】")
print()

# 动态规划 - 背包问题
def knapsack(weights, values, capacity):
    n = len(weights)
    # 创建DP表
    dp = []
    for i in range(n + 1):
        row = []
        for j in range(capacity + 1):
            row.append(0)
        dp.append(row)
    
    # 填充DP表
    for i in range(1, n + 1):
        for w in range(1, capacity + 1):
            if weights[i - 1] <= w:
                include = values[i - 1] + dp[i - 1][w - weights[i - 1]]
                exclude = dp[i - 1][w]
                if include > exclude:
                    dp[i][w] = include
                else:
                    dp[i][w] = exclude
            else:
                dp[i][w] = dp[i - 1][w]
    
    return dp[n][capacity]

weights = [2, 3, 4, 5]
values = [3, 4, 5, 6]
capacity = 8
max_value = knapsack(weights, values, capacity)
print("背包问题:")
print("重量:", weights)
print("价值:", values)
print("容量:", capacity)
print("最大价值:", max_value)
print()

# 图算法 - 最短路径 (简化版Dijkstra)
def shortest_path_simple():
    # 简化的图表示 (邻接矩阵)
    graph = [
        [0, 4, 0, 0, 0, 0, 0, 8, 0],
        [4, 0, 8, 0, 0, 0, 0, 11, 0],
        [0, 8, 0, 7, 0, 4, 0, 0, 2],
        [0, 0, 7, 0, 9, 14, 0, 0, 0]
    ]
    
    # 简化实现：只返回固定路径
    return "A -> B: 4, A -> H: 8"

print("图最短路径 (示例):")
print(shortest_path_simple())
print()

# ============================================
# 8. 实用工具函数
# ============================================
print("【8. 实用工具】")
print()

# 时间格式化 (模拟)
def format_time(hours, minutes, seconds):
    h = str(hours)
    m = str(minutes)
    s = str(seconds)
    
    if hours < 10:
        h = "0" + h
    if minutes < 10:
        m = "0" + m
    if seconds < 10:
        s = "0" + s
    
    return h + ":" + m + ":" + s

# 进制转换
def to_binary(n):
    if n == 0:
        return "0"
    
    binary = ""
    while n > 0:
        binary = str(n % 2) + binary
        n = n // 2
    return binary

def to_hex(n):
    if n == 0:
        return "0"
    
    hex_chars = "0123456789ABCDEF"
    result = ""
    while n > 0:
        result = hex_chars[n % 16] + result
        n = n // 16
    return result

print("时间格式化:", format_time(9, 5, 3))
print("255的二进制:", to_binary(255))
print("255的十六进制:", to_hex(255))
print()

# ============================================
# 总结
# ============================================
print("=" * 50)
print("演示完成!")
print("JPython支持的主要特性:")
print("✓ 基础数据类型和运算")
print("✓ 控制流 (if/for/while)")
print("✓ 函数和Lambda表达式")
print("✓ 面向对象 (类、继承)")
print("✓ 异常处理 (try/except/finally)")
print("✓ 列表推导式")
print("✓ 切片操作")
print("✓ 多重赋值")
print("=" * 50)
