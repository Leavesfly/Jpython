# JPython - Java实现的Python解释器

<div align="center">

**一个功能完整、教育级的Python解释器，使用纯Java从零实现**

[![Java Version](https://img.shields.io/badge/Java-11%2B-orange.svg)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.6%2B-blue.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-Educational-green.svg)]()

[特性](#核心特性) • [快速开始](#快速开始) • [架构设计](#架构设计) • [示例代码](#示例程序) • [开发指南](#扩展开发)

</div>

---

## 📖 项目简介

JPython是一个用纯Java实现的Python解释器，从词法分析到语法解析，从AST构建到解释执行，完整展示了解释器的实现原理。这不仅仅是一个编程语言的模仿，更是编译原理和解释器设计的实战教程。

### 🎯 项目目标

- **教育性**: 帮助理解解释器的工作原理
- **完整性**: 实现Python核心语法和常用特性
- **可扩展**: 清晰的架构设计，易于添加新功能
- **实用性**: 支持运行真实的Python算法和数据结构代码

### ✨ 核心特性

#### 编译器前端
- ✅ **词法分析器** - 手写Lexer，支持Python缩进语法
- ✅ **语法分析器** - 递归下降解析器，生成抽象语法树
- ✅ **AST系统** - 32种AST节点，完整表达Python语法

#### 运行时系统
- ✅ **动态类型系统** - 18种运行时类型（PyObject体系）
- ✅ **作用域管理** - 词法作用域、闭包支持
- ✅ **面向对象** - 类、继承、方法绑定
- ✅ **异常处理** - try/except/finally机制
- ✅ **模块系统** - import/from...import，包结构支持

#### 高级特性
- ✅ **Lambda表达式** - 匿名函数支持
- ✅ **列表推导式** - 支持条件过滤和嵌套
- ✅ **切片操作** - list[start:stop:step]
- ✅ **多重赋值** - a, b = 1, 2
- ✅ **字符串格式化** - str.format()
- ✅ **迭代器协议** - for...in支持

#### 开发工具
- ✅ **REPL交互模式** - 即时代码执行
- ✅ **文件执行** - 运行.py脚本
- ✅ **调试模式** - Token流和AST可视化

---

## 🚀 快速开始

### 环境要求

| 组件 | 版本要求 | 说明 |
|------|----------|------|
| Java | 11+ | JDK 11或更高版本 |
| Maven | 3.6+ | 构建工具 |
| OS | Any | Windows/Linux/macOS均支持 |

### 安装步骤

#### 1️⃣ 克隆仓库

```bash
# 克隆项目（或下载源码）
git clone <repository-url>
cd Jpython
```

#### 2️⃣ 构建项目

```bash
# 使用Maven构庺（生成可执行JAR）
mvn clean package

# 或使用提供的构建脚本
chmod +x build.sh
./build.sh
```

#### 3️⃣ 验证安装

```bash
# 检查JAR文件是否生成
ls -lh target/jpython-1.0.0-jar-with-dependencies.jar

# 运行简单测试
java -jar target/jpython-1.0.0-jar-with-dependencies.jar -c "print('Hello JPython!')"
```

### 运行模式

JPython支持3种运行模式：

#### 📝 模式1: REPL交互式

进入交互式编程环境，适合实验和调试。

```bash
java -jar target/jpython-1.0.0-jar-with-dependencies.jar
```

示例交互：
```python
>>> x = 10
>>> y = 20
>>> print(x + y)
30
>>> def greet(name):
...     return "Hello, " + name
... 
>>> greet("World")
'Hello, World'
>>> exit()
```

#### 📄 模式2: 文件执行

执行完整的Python脚本文件。

```bash
# 执行单个脚本
java -jar target/jpython-1.0.0-jar-with-dependencies.jar script.py

# 执行示例程序
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_algorithms.py
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_comprehensive.py
```

#### ⚡ 模式3: 命令行代码

直接执行代码字符串，适合快速测试。

```bash
# 执行单行代码
java -jar target/jpython-1.0.0-jar-with-dependencies.jar -c "print('Hello')"

# 执行复杂表达式
java -jar target/jpython-1.0.0-jar-with-dependencies.jar -c "print([x*x for x in range(10)])"
```

---

## 📚 支持的Python特性

### 📑 数据类型

<table>
<tr>
<td width="50%">

**基本类型**
- `int` - 整数
- `float` - 浮点数
- `str` - 字符串
- `bool` - 布尔值
- `None` - 空值

</td>
<td width="50%">

**集合类型**
- `list` - 列表（可变）
- `dict` - 字典
- `tuple` - 元组（不可变）

</td>
</tr>
</table>

### ⚙️ 运算符

<table>
<tr>
<td width="33%">

**算术运算**
```python
+  # 加法
-  # 减法
*  # 乘法
/  # 除法
// # 整除
%  # 取模
** # 幂运算
```

</td>
<td width="33%">

**比较运算**
```python
==  # 相等
!=  # 不等
<   # 小于
>   # 大于
<=  # 小于等于
>=  # 大于等于
in  # 成员运算
is  # 身份运算
```

</td>
<td width="33%">

**逻辑运算**
```python
and  # 逻辑与
or   # 逻辑或
not  # 逻辑非
```

</td>
</tr>
</table>

### 🔥 高级特性

<details>
<summary><b>1️⃣ 异常处理 (try/except/finally)</b></summary>

```python
try:
    result = 10 / 0
except ZeroDivisionError:
    print("错误：除数为0")
finally:
    print("清理代码")
```

</details>

<details>
<summary><b>2️⃣ Lambda表达式</b></summary>

```python
# 基本Lambda
add = lambda x, y: x + y
print(add(3, 5))  # 8

# 结合列表推导式
square = lambda x: x * x
numbers = [1, 2, 3, 4, 5]
result = [square(n) for n in numbers]
print(result)  # [1, 4, 9, 16, 25]
```

</details>

<details>
<summary><b>3️⃣ 列表推导式</b></summary>

```python
# 基础推导
squares = [x*x for x in range(10)]
# [0, 1, 4, 9, 16, 25, 36, 49, 64, 81]

# 带条件过滤
evens = [x for x in range(20) if x % 2 == 0]
# [0, 2, 4, 6, 8, 10, 12, 14, 16, 18]

# 嵌套推导
matrix = [[i*j for j in range(3)] for i in range(3)]
# [[0, 0, 0], [0, 1, 2], [0, 2, 4]]
```

</details>

<details>
<summary><b>4️⃣ 切片操作 (Slicing)</b></summary>

```python
numbers = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9]

print(numbers[2:5])    # [2, 3, 4]
print(numbers[:3])     # [0, 1, 2]
print(numbers[5:])     # [5, 6, 7, 8, 9]
print(numbers[::2])    # [0, 2, 4, 6, 8]  - 步长为2
print(numbers[1:8:2])  # [1, 3, 5, 7]     - 指定范围和步长

# 字符串切片
text = "Hello World"
print(text[0:5])   # "Hello"
print(text[6:])    # "World"
```

</details>

<details>
<summary><b>5️⃣ 多重赋值/解包 (Unpacking)</b></summary>

```python
# 同时赋值多个变量
a, b = 10, 20
print(a, b)  # 10 20

# 从列表解包
x, y, z = [1, 2, 3]
print(x, y, z)  # 1 2 3

# 交换变量值
a, b = b, a
print(a, b)  # 20 10
```

</details>

<details>
<summary><b>6️⃣ 字符串格式化</b></summary>

```python
name = "Alice"
age = 25

# format()方法
msg = "Hello {}, you are {} years old".format(name, age)
print(msg)  # "Hello Alice, you are 25 years old"

# 多个参数
template = "Result: {} + {} = {}".format(10, 20, 30)
print(template)  # "Result: 10 + 20 = 30"
```

</details>

<details>
<summary><b>7️⃣ 面向对象编程 (OOP)</b></summary>

```python
# 基础类定义
class Person:
    def __init__(self, name, age):
        self.name = name
        self.age = age
    
    def greet(self):
        return "Hello, I'm " + self.name
    
    def get_age(self):
        return self.age

p = Person("Alice", 30)
print(p.greet())    # "Hello, I'm Alice"
print(p.get_age())  # 30

# 类的继承
class Student(Person):
    def __init__(self, name, age, grade):
        Person.__init__(self, name, age)
        self.grade = grade
    
    def study(self):
        return self.name + " is studying"

s = Student("Bob", 20, "A")
print(s.greet())   # 继承父类方法
print(s.study())   # 子类自己的方法
```

</details>

<details>
<summary><b>8️⃣ 模块导入系统</b></summary>

```python
# 导入内置模块
import math
print(math.pi)      # 3.141592653589793
print(math.sqrt(16)) # 4.0

# 选择性导入
from math import sin, cos
print(sin(0))  # 0.0
print(cos(0))  # 1.0

# 别名导入
import random as rand
print(rand.random())  # 0.xxx (随机数)

# 自定义模块
import mymath
print(mymath.add(10, 20))  # 30
```

</details>

### 📦 内置函数与模块

<table>
<tr>
<td width="50%">

**常用内置函数**
```python
print(*args)        # 输出
len(obj)            # 获取长度
range(start, stop)  # 生成范围
type(obj)           # 获取类型
str(obj)            # 转字符串
int(obj)            # 转整数
float(obj)          # 转浮点数
bool(obj)           # 转布尔值
```

</td>
<td width="50%">

**math模块**
```python
import math

math.pi           # 3.141592...
math.e            # 2.718281...
math.sqrt(x)      # 平方根
math.sin(x)       # 正弦
math.cos(x)       # 余弦
math.tan(x)       # 正切
math.floor(x)     # 向下取整
math.ceil(x)      # 向上取整
math.pow(x, y)    # 幂运算
```

</td>
</tr>
<tr>
<td width="50%">

**sys模块**
```python
import sys

sys.version       # Python版本
sys.platform      # 平台信息
sys.argv          # 命令行参数
```

</td>
<td width="50%">

**random模块**
```python
import random

random.random()     # [0.0, 1.0)随机数
random.randint(a,b) # [a, b]随机整数
random.choice(list) # 随机选择元素
```

</td>
</tr>
</table>

---

## 💻 示例程序

### 🎯 基础算法示例

<details>
<summary><b>🔢 斐波那契数列</b></summary>

```python
def fibonacci(n):
    if n <= 1:
        return n
    return fibonacci(n - 1) + fibonacci(n - 2)

for i in range(10):
    print("fib(" + str(i) + ") =", fibonacci(i))

# 输出:
# fib(0) = 0
# fib(1) = 1
# fib(2) = 1
# fib(3) = 2
# fib(4) = 3
# fib(5) = 5
# ...
```

</details>

<details>
<summary><b>⚡ 快速排序</b></summary>

```python
def quicksort(arr):
    if len(arr) <= 1:
        return arr
    
    pivot = arr[len(arr) // 2]
    left = [x for x in arr if x < pivot]
    middle = [x for x in arr if x == pivot]
    right = [x for x in arr if x > pivot]
    
    return quicksort(left) + middle + quicksort(right)

numbers = [3, 6, 8, 10, 1, 2, 1]
print(quicksort(numbers))
# 输出: [1, 1, 2, 3, 6, 8, 10]
```

</details>

<details>
<summary><b>🔍 二分查找</b></summary>

```python
def binary_search(arr, target):
    left = 0
    right = len(arr) - 1
    
    while left <= right:
        mid = (left + right) // 2
        if arr[mid] == target:
            return mid
        elif arr[mid] < target:
            left = mid + 1
        else:
            right = mid - 1
    
    return -1

sorted_data = [1, 2, 3, 6, 8, 10]
print(binary_search(sorted_data, 6))  # 3
print(binary_search(sorted_data, 5))  # -1
```

</details>

### 🏗️ 数据结构实现

<details>
<summary><b>📦 栈 (Stack)</b></summary>

```python
class Stack:
    def __init__(self):
        self.items = []
    
    def push(self, item):
        self.items.append(item)
    
    def pop(self):
        if len(self.items) > 0:
            return self.items.pop()
        return None
    
    def peek(self):
        if len(self.items) > 0:
            return self.items[len(self.items) - 1]
        return None
    
    def is_empty(self):
        return len(self.items) == 0

stack = Stack()
stack.push(10)
stack.push(20)
stack.push(30)
print(stack.peek())  # 30
print(stack.pop())   # 30
```

</details>

<details>
<summary><b>📤 队列 (Queue)</b></summary>

```python
class Queue:
    def __init__(self):
        self.items = []
    
    def enqueue(self, item):
        self.items.append(item)
    
    def dequeue(self):
        if len(self.items) > 0:
            first = self.items[0]
            self.items = self.items[1:]
            return first
        return None
    
    def is_empty(self):
        return len(self.items) == 0

queue = Queue()
queue.enqueue("A")
queue.enqueue("B")
queue.enqueue("C")
print(queue.dequeue())  # "A"
```

</details>

<details>
<summary><b>🔗 链表 (Linked List)</b></summary>

```python
class Node:
    def __init__(self, data):
        self.data = data
        self.next = None

class LinkedList:
    def __init__(self):
        self.head = None
    
    def append(self, data):
        new_node = Node(data)
        if self.head is None:
            self.head = new_node
            return
        
        current = self.head
        while current.next is not None:
            current = current.next
        current.next = new_node
    
    def display(self):
        elements = []
        current = self.head
        while current is not None:
            elements.append(current.data)
            current = current.next
        return elements

llist = LinkedList()
llist.append(1)
llist.append(2)
llist.append(3)
print(llist.display())  # [1, 2, 3]
```

</details>

### 🎯 面向对象示例

<details>
<summary><b>🏦 银行账户系统</b></summary>

```python
class BankAccount:
    def __init__(self, owner, balance):
        self.owner = owner
        self.balance = balance
        self.transactions = []
    
    def deposit(self, amount):
        self.balance = self.balance + amount
        self.transactions.append("+" + str(amount))
        return self.balance
    
    def withdraw(self, amount):
        if amount > self.balance:
            return "余额不足"
        self.balance = self.balance - amount
        self.transactions.append("-" + str(amount))
        return self.balance
    
    def get_info(self):
        return self.owner + "的账户: " + str(self.balance)

# 继承示例
class SavingsAccount(BankAccount):
    def __init__(self, owner, balance, rate):
        BankAccount.__init__(self, owner, balance)
        self.interest_rate = rate
    
    def add_interest(self):
        interest = self.balance * self.interest_rate
        self.balance = self.balance + interest
        return interest

account = BankAccount("张三", 1000)
account.deposit(500)
print(account.get_info())  # 张三的账户: 1500

savings = SavingsAccount("李四", 5000, 0.05)
interest = savings.add_interest()
print("利息:", interest)  # 250.0
```

</details>

### 🌟 更多示例

项目包含丰富的示例程序，在 `demos/` 目录下：

```bash
# 算法演示（排序、查找、数据结构）
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_algorithms.py

# 综合功能演示（OOP、异常处理、动态规划）
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_comprehensive.py

# 数学计算
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_math.py

# 文本处理
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_text_processing.py

# 简单游戏
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_game.py
```

---

## 🏛️ 架构设计

### 📦 模块结构

```
JPython/
├── src/main/java/com/jpython/
│   ├── JPython.java              🚀 主入口和REPL
│   ├── lexer/                    🔍 词法分析层
│   │   ├── Lexer.java           - 词法分析器
│   │   ├── Token.java           - Token定义
│   │   └── TokenType.java       - Token类型枚举
│   ├── parser/                   🌳 语法分析层
│   │   ├── SimpleParser.java    - 递归下降解析器
│   │   └── ast/                 - AST节点（32个类）
│   │       ├── ASTNode.java
│   │       ├── Expression.java   - 表达式基类
│   │       ├── Statement.java    - 语句基类
│   │       ├── BinaryOp.java     - 二元运算
│   │       ├── FunctionCall.java - 函数调用
│   │       ├── ClassDef.java     - 类定义
│   │       └── ...
│   ├── runtime/                  ⚡ 运行时类型系统
│   │   ├── PyObject.java        - 基类
│   │   ├── PyInteger.java       - 整数类型
│   │   ├── PyFloat.java         - 浮点类型
│   │   ├── PyString.java        - 字符串类型
│   │   ├── PyList.java          - 列表类型
│   │   ├── PyDict.java          - 字典类型
│   │   ├── PyFunction.java      - 函数对象
│   │   ├── PyClass.java         - 类对象
│   │   ├── PyInstance.java      - 实例对象
│   │   ├── PyException.java     - 异常对象
│   │   └── ...
│   ├── interpreter/              🛠️ 解释执行层
│   │   ├── SimpleInterpreter.java - 解释器核心
│   │   ├── Environment.java      - 作用域管理
│   │   ├── ModuleLoader.java     - 模块加载器
│   │   └── BuiltinModules.java   - 内置模块
│   └── exception/                ⚠️ 异常处理
│       ├── JPythonException.java  - 编译时异常
│       └── PythonException.java   - 运行时异常
├── demos/                        🌟 示例程序
├── modules/                      📦 自定义模块
└── docs/                         📚 详细文档
```

### 🔄 执行流程

```mermaid
graph TB
    A[Python源代码] --> B[Lexer 词法分析]
    B --> C[Token流]
    C --> D[Parser 语法分析]
    D --> E[AST 抽象语法树]
    E --> F[Interpreter 解释执行]
    F --> G[执行结果]
    
    style A fill:#e1f5ff
    style G fill:#c8e6c9
```

### 🧱 核心组件

#### 1️⃣ 词法分析器 (Lexer)

**职责**: 将源代码字符串转换为Token流

**关键特性**:
- 支持Python缩进语法（INDENT/DEDENT）
- 缩进栈管理
- 关键字识别
- 行号列号跟踪（用于错误报告）

**Token类型示例**:
```
Keywords: IF, ELSE, DEF, CLASS, RETURN...
Operators: PLUS, MINUS, STAR, EQ, LT...
Literals: INTEGER, FLOAT, STRING
Structure: INDENT, DEDENT, NEWLINE
```

#### 2️⃣ 语法分析器 (Parser)

**职责**: 将Token流转换为AST

**解析策略**: 递归下降解析
- 每个语法规则对应一个方法
- 通过方法调用层次实现运算符优先级

**运算符优先级（从低到高）**:
```
parseOr()           # or
  → parseAnd()       # and
    → parseNot()      # not
      → parseComp()    # ==, !=, <, >
        → parseTerm()   # +, -
          → parseFactor() # *, /, %
            → parsePower()  # **
              → parseUnary()  # -x
                → parsePostfix() # f(), a[i], o.x
                  → parsePrimary() # 字面量
```

#### 3️⃣ AST节点系统

**类层次结构**:
```
ASTNode (抽象基类)
├── Expression (表达式)
│   ├── Literal (字面量)
│   ├── BinaryOp (二元运算)
│   ├── UnaryOp (一元运算)
│   ├── FunctionCall (函数调用)
│   ├── ListLiteral (列表)
│   ├── DictLiteral (字典)
│   └── ...
└── Statement (语句)
    ├── Assignment (赋值)
    ├── IfStatement (if)
    ├── WhileStatement (while)
    ├── ForStatement (for)
    ├── FunctionDef (函数定义)
    ├── ClassDef (类定义)
    └── ...
```

#### 4️⃣ 解释器 (Interpreter)

**设计模式**: Visitor模式

**执行机制**:
- 遍历AST，对每个节点调用对应的visit方法
- 返回PyObject类型的运行时对象

**作用域管理**:
```
Environment (作用域链)
  ├── variables: Map<String, PyObject>
  └── parent: Environment

全局作用域
  └── 函数作用域
      └── 块作用域
```

#### 5️⃣ 运行时类型系统

**PyObject体系** (所有Python对象的基类):

| 类型 | 说明 | 核心方法 |
|------|------|----------|
| PyNone | None值 | toBoolean() |
| PyBool | 布尔值 | getValue() |
| PyInteger | 整数 | getValue(), add(), sub()... |
| PyFloat | 浮点数 | getValue(), add(), sub()... |
| PyString | 字符串 | getValue(), concat(), slice() |
| PyList | 列表 | getElements(), append(), slice() |
| PyDict | 字典 | get(), set(), keys() |
| PyTuple | 元组 | getElements() (不可变) |
| PyFunction | 用户函数 | call(), getParameters() |
| PyBuiltinFunction | 内置函数 | call() |
| PyClass | 类对象 | instantiate(), getSuperclass() |
| PyInstance | 实例对象 | getAttribute(), setAttribute() |
| PyBoundMethod | 绑定方法 | call() (self自动传入) |
| PyModule | 模块对象 | getAttribute() |
| PyException | 异常对象 | getMessage(), getType() |
| PyIterator | 迭代器 | next(), hasNext() |
| PySlice | 切片对象 | getStart(), getStop(), getStep() |

### 🔑 关键技术实现

<details>
<summary><b>❓ Python缩进处理</b></summary>

**挑战**: Python使用缩进而非花括号标识代码块

**解决方案**: 缩进栈

```java
Stack<Integer> indentStack = new Stack<>();
indentStack.push(0);  // 初始缩进为0

// 遇到新行，计算当前缩进
int currentIndent = countSpaces();
int topIndent = indentStack.peek();

if (currentIndent > topIndent) {
    // 缩进增加 → INDENT
    indentStack.push(currentIndent);
    emit(INDENT);
} else if (currentIndent < topIndent) {
    // 缩进减少 → 多DEDENT
    while (indentStack.peek() > currentIndent) {
        indentStack.pop();
        emit(DEDENT);
    }
}
```

</details>

<details>
<summary><b>❓ 闭包实现</b></summary>

**原理**: 函数定义时捕捉当前环境

```java
public class PyFunction extends PyObject {
    private List<String> parameters;
    private List<Statement> body;
    private Environment closure;  // 关键：保存定义时的环境
    
    public PyObject call(PyObject... args) {
        // 创建新环境，父环境是closure
        Environment funcEnv = new Environment(closure);
        // ...
    }
}
```

</details>

<details>
<summary><b>❓ 方法绑定机制</b></summary>

**问题**: Python中 `obj.method()` 如何自动传入self？

**解决**: PyBoundMethod

```java
// 属性访问时
PyObject attr = instance.getAttribute("method");
if (attr instanceof PyFunction) {
    // 返回PyBoundMethod，绑定instance和function
    return new PyBoundMethod(instance, (PyFunction) attr);
}

// 调用时
if (function instanceof PyBoundMethod) {
    // 自动将instance插入参数列表第一位
    args.add(0, boundMethod.getInstance());
}
```

</details>

---

## 🛠️ 扩展开发

### 🔌 添加新的内置函数

在 [SimpleInterpreter.setupBuiltins()](file:///Users/yefei.yf/QoderCLI/Jpython/src/main/java/com/jpython/interpreter/SimpleInterpreter.java) 中注册：

```java
public void setupBuiltins() {
    // 现有内置函数
    globalEnv.define("print", new PyBuiltinFunction("print", args -> {
        // ...
    }));
    
    // 添加自定义函数
    globalEnv.define("sorted", new PyBuiltinFunction("sorted", args -> {
        if (args.length == 0) {
            throw new RuntimeException("sorted() requires at least 1 argument");
        }
        
        PyList list = (PyList) args[0];
        List<PyObject> elements = new ArrayList<>(list.getElements());
        
        // 实现排序逻辑
        elements.sort((a, b) -> {
            PyInteger aInt = (PyInteger) a;
            PyInteger bInt = (PyInteger) b;
            return Integer.compare(aInt.getValue(), bInt.getValue());
        });
        
        return new PyList(elements);
    }));
}
```

### 📦 添加新的数据类型

继承 [PyObject](file:///Users/yefei.yf/QoderCLI/Jpython/src/main/java/com/jpython/runtime/PyObject.java) 并实现必要方法：

```java
public class PySet extends PyObject {
    private Set<PyObject> elements;
    
    public PySet() {
        this.elements = new HashSet<>();
    }
    
    @Override
    public String getTypeName() {
        return "set";
    }
    
    @Override
    public boolean toBoolean() {
        return !elements.isEmpty();
    }
    
    @Override
    public String toStr() {
        StringBuilder sb = new StringBuilder("{");
        int i = 0;
        for (PyObject elem : elements) {
            if (i > 0) sb.append(", ");
            sb.append(elem.toStr());
            i++;
        }
        sb.append("}");
        return sb.toString();
    }
    
    // 自定义方法
    public void add(PyObject obj) {
        elements.add(obj);
    }
    
    public boolean contains(PyObject obj) {
        return elements.contains(obj);
    }
}
```

### ➕ 添加新的语法特性

以添加 `with` 语句为例：

**1. 在 [TokenType](file:///Users/yefei.yf/QoderCLI/Jpython/src/main/java/com/jpython/lexer/TokenType.java) 添加**
```java
public enum TokenType {
    // ...
    WITH,  // 新增
    // ...
}
```

**2. 在 [Lexer](file:///Users/yefei.yf/QoderCLI/Jpython/src/main/java/com/jpython/lexer/Lexer.java) 添加关键字**
```java
private static final Map<String, TokenType> KEYWORDS = Map.ofEntries(
    // ...
    Map.entry("with", TokenType.WITH),
    // ...
);
```

**3. 创建 AST 节点** `parser/ast/WithStatement.java`
```java
public class WithStatement extends Statement {
    private Expression contextExpr;
    private String varName;
    private List<Statement> body;
    
    // 构造函数、getters...
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitWithStatement(this);
    }
}
```

**4. 在 [SimpleParser](file:///Users/yefei.yf/QoderCLI/Jpython/src/main/java/com/jpython/parser/SimpleParser.java) 添加解析方法**
```java
private Statement parseStatement() {
    // ...
    if (match(TokenType.WITH)) {
        return parseWithStatement();
    }
    // ...
}

private WithStatement parseWithStatement() {
    Expression contextExpr = parseExpression();
    String varName = null;
    
    if (match(TokenType.AS)) {
        Token varToken = consume(TokenType.IDENTIFIER);
        varName = varToken.getValue().toString();
    }
    
    consume(TokenType.COLON);
    consume(TokenType.NEWLINE);
    consume(TokenType.INDENT);
    
    List<Statement> body = parseBlock();
    
    consume(TokenType.DEDENT);
    
    return new WithStatement(contextExpr, varName, body);
}
```

**5. 在 [SimpleInterpreter](file:///Users/yefei.yf/QoderCLI/Jpython/src/main/java/com/jpython/interpreter/SimpleInterpreter.java) 实现执行逻辑**
```java
@Override
public PyObject visitWithStatement(WithStatement node) {
    // 计算上下文管理器表达式
    PyObject contextManager = evaluate(node.getContextExpr());
    
    // 调用 __enter__ 方法
    PyObject enterResult = contextManager.getAttribute("__enter__").call();
    
    // 如果有as子句，绑定变量
    if (node.getVarName() != null) {
        currentEnv.define(node.getVarName(), enterResult);
    }
    
    try {
        // 执行with块
        for (Statement stmt : node.getBody()) {
            execute(stmt);
        }
    } finally {
        // 始终调用 __exit__ 方法
        contextManager.getAttribute("__exit__").call();
    }
    
    return PyNone.INSTANCE;
}
```

### 🧰 添加内置模块

在 [BuiltinModules](file:///Users/yefei.yf/QoderCLI/Jpython/src/main/java/com/jpython/interpreter/BuiltinModules.java) 中添加：

```java
public class BuiltinModules {
    public static PyModule getBuiltinModule(String name) {
        switch (name) {
            case "math":
                return createMathModule();
            case "sys":
                return createSysModule();
            case "random":
                return createRandomModule();
            // 添加新模块
            case "os":
                return createOsModule();
            default:
                return null;
        }
    }
    
    private static PyModule createOsModule() {
        PyModule os = new PyModule("os");
        
        // getcwd()
        os.define("getcwd", new PyBuiltinFunction("getcwd", args -> {
            return new PyString(System.getProperty("user.dir"));
        }));
        
        // listdir()
        os.define("listdir", new PyBuiltinFunction("listdir", args -> {
            String path = args.length > 0 ? 
                ((PyString) args[0]).getValue() : ".";
            File dir = new File(path);
            String[] files = dir.list();
            
            List<PyObject> pyFiles = new ArrayList<>();
            for (String file : files) {
                pyFiles.add(new PyString(file));
            }
            
            return new PyList(pyFiles);
        }));
        
        return os;
    }
}
```

---

## 📊 性能说明与测试

### ⚡ 性能特点

JPython是解释执行实现，性能特点如下：

| 指标 | 表现 | 说明 |
|------|------|------|
| **启动速度** | ⭐⭐⭐⭐☆ | JVM预热后启动快速 |
| **执行速度** | ⭐⭐☆☆☆ | 纯AST解释，无JIT优化 |
| **内存占用** | ⭐⭐⭐☆☆ | 中等（Java堆空间） |
| **并发性** | ⭐☆☆☆☆ | 单线程执行 |

**适用场景**:
- ✅ 学习和教育
- ✅ 算法原型验证
- ✅ 小型脚本自动化
- ✅ 概念验证 (PoC)

**不适合**:
- ❌ 生产环境
- ❌ 性能敏感应用
- ❌ 大规模数据处理
- ❌ 高并发场景

### 🧪 运行测试

#### 基础功能测试

```bash
# 进入demos目录
cd demos

# 运行基础测试套件
chmod +x run_tests.sh
./run_tests.sh

# 或手动运行单个测试
java -jar ../target/jpython-1.0.0-jar-with-dependencies.jar test_basic.py
java -jar ../target/jpython-1.0.0-jar-with-dependencies.jar test_class.py
java -jar ../target/jpython-1.0.0-jar-with-dependencies.jar test_import.py
java -jar ../target/jpython-1.0.0-jar-with-dependencies.jar test_advanced.py
```

#### Java单元测试

```bash
# 运行Maven测试
mvn test

# 运行特定测试类
mvn test -Dtest=LexerTest
mvn test -Dtest=ParserTest
mvn test -Dtest=InterpreterTest
```

#### 调试模式

```bash
# 显示Token流（词法分析结果）
export DEBUG_TOKENS=1
java -jar target/jpython-1.0.0-jar-with-dependencies.jar script.py

# 显示AST（语法分析结果）
export DEBUG_AST=1
java -jar target/jpython-1.0.0-jar-with-dependencies.jar script.py

# 详细调试信息
export DEBUG=1
java -jar target/jpython-1.0.0-jar-with-dependencies.jar
```

### 📝 测试覆盖

项目包含全面的测试用例：

<table>
<tr>
<th>测试类型</th>
<th>文件</th>
<th>覆盖内容</th>
</tr>
<tr>
<td>🟢 基础语法</td>
<td><code>test_basic.py</code></td>
<td>变量、运算符、控制流、函数</td>
</tr>
<tr>
<td>🔵 类和对象</td>
<td><code>test_class.py</code></td>
<td>类定义、继承、方法调用</td>
</tr>
<tr>
<td>🟡 模块系统</td>
<td><code>test_import.py</code></td>
<td>import, from...import, 包结构</td>
</tr>
<tr>
<td>🟠 高级特性</td>
<td><code>test_advanced.py</code></td>
<td>Lambda、推导式、切片、异常</td>
</tr>
<tr>
<td>🟣 算法实现</td>
<td><code>demo_algorithms.py</code></td>
<td>排序、查找、数据结构</td>
</tr>
<tr>
<td>🟪 综合测试</td>
<td><code>demo_comprehensive.py</code></td>
<td>OOP、动态规划、实用工具</td>
</tr>
</table>

---

## ⚠️ 已知限制

### ❌ 不支持的特性

<table>
<tr>
<td width="50%">

**语法特性**
- ✘️ 装饰器 (`@decorator`)
- ✘️ `with` 语句
- ✘️ 生成器 (`yield`)
- ✘️ 协程 (`async`/`await`)
- ✘️ 元类 (`metaclass`)
- ✘️ `*args` 和 `**kwargs`
- ✘️ f-string (`f"{var}"`)
- ✘️ Walrus 运算符 (`:=`)

</td>
<td width="50%">

**高级特性**
- ✘️ 魔术方法（部分支持）
  - ✅ `__init__`
  - ✘️ `__str__`, `__repr__`
  - ✘️ `__add__`, `__eq__` 等
- ✘️ 类方法 (`@classmethod`)
- ✘️ 静态方法 (`@staticmethod`)
- ✘️ 属性装饰器 (`@property`)
- ✘️ 多重继承

</td>
</tr>
</table>

### 🚧 性能限制

- **无JIT编译** - 纯AST解释执行，未优化
- **无字节码缓存** - 每次运行都重新解析
- **递归深度限制** - 受JVM栈大小限制
- **单线程执行** - 不支持多线程/并发

### 📚 标准库限制

- **内置模块** - 仅实现 `math`, `sys`, `random`
- **第三方库** - 不支持导入Python标准库
- **C扩展** - 无法使用C/C++编写的扩展模块
- **平台API** - 不支持系统级API调用

---

## ❓ 常见问题 (FAQ)

<details>
<summary><b>Q: 为什么叫JPython？与Jython项目有关系吗？</b></summary>

**A:** JPython代表"Java Python"——一个用Java实现的Python解释器。本项目与官方的[Jython项目](https://www.jython.org/)无关，是一个独立的教育性项目。Jython是用于生产环境的成熟项目，而JPython侧重学习和教育。

</details>

<details>
<summary><b>Q: 能运行所有Python代码吗？</b></summary>

**A:** 不能。JPython支持Python核心语法和常用特性，但不支持：
- Python标准库（仅有math, sys, random）
- 高级特性（装饰器、生成器、async）
- C扩展模块（numpy, pandas等）

适合运行纯 Python 算法和数据结构代码。

</details>

<details>
<summary><b>Q: 性能如何？能用于生产吗？</b></summary>

**A:** JPython是教育项目，**不适合生产环境**：
- ✅ 优势：启动快、代码清晰、易于理解
- ❌ 劣势：执行速度慢、无优化、功能不全

如需生产级Python-on-JVM，请使用[Jython](https://www.jython.org/)或[GraalPython](https://www.graalvm.org/python/)。

</details>

<details>
<summary><b>Q: 如何贡献代码或报告问题？</b></summary>

**A:** 这是一个学习项目，鼓励你：
1. **Fork项目** - 自行扩展功能
2. **阅读源码** - 学习解释器实现
3. **实验修改** - 尝试添加新特性
4. **报告问题** - 在GitHub Issues中提出

</details>

<details>
<summary><b>Q: 遇到Bug或错误怎么办？</b></summary>

**A:** 调试步骤：
1. **启用调试模式** - 查看Token流和AST
   ```bash
   export DEBUG_TOKENS=1
   export DEBUG_AST=1
   java -jar target/jpython-1.0.0-jar-with-dependencies.jar script.py
   ```

2. **检查语法** - 确认使用了支持的特性

3. **简化代码** - 逐步排除问题

4. **查看源码** - 在 `src/` 中查找实现逻辑

</details>

<details>
<summary><b>Q: 如何学习解释器实现？</b></summary>

**A:** 建议学习路径：
1. **阅读文档** - 先查看 `docs/` 目录下的详细文档
2. **运行示例** - 执行 `demos/` 中的程序，观察效果
3. **阅读源码** - 按顺序阅读：
   - `lexer/Lexer.java` - 词法分析
   - `parser/SimpleParser.java` - 语法分析
   - `interpreter/SimpleInterpreter.java` - 解释执行
4. **动手实践** - 尝试添加新功能

推荐资源：
- 📚 [Crafting Interpreters](https://craftinginterpreters.com/)
- 📚 龙书 (Compilers: Principles, Techniques, and Tools)
- 📚 [Python官方文档](https://docs.python.org/)

</details>

<details>
<summary><b>Q: 能在安卓/iOS上运行吗？</b></summary>

**A:** 理论上可以，但需要：
- **安卓** - 需要JVM环境（如Android Studio）
- **iOS** - 需要特殊处理，Java在iOS上支持有限

建议在桌面端（Windows/Linux/macOS）使用。

</details>

---

## 📚 学习资源

### 📖 推荐书籍

- **[Crafting Interpreters](https://craftinginterpreters.com/)** by Robert Nystrom
  - 经典解释器实现教程，在线免费
  - 从词法分析到虚拟机的完整实现

- **Compilers: Principles, Techniques, and Tools** (龙书)
  - 编译原理的权威教材
  - 覆盖词法、语法、优化等内容

- **[Python官方文档](https://docs.python.org/)**
  - Python语法和语义参考
  - 标准库文档

### 🎓 相关课程

- **MIT 6.035** - 计算机语言工程
- **Stanford CS143** - 编译器设计
- **Coursera: Compilers** by Stanford University

### 🔗 在线资源

- [Python语言参考](https://docs.python.org/3/reference/)
- [Java语言规范](https://docs.oracle.com/javase/specs/)
- [AST Explorer](https://astexplorer.net/) - AST可视化工具

---

## 📈 版本历史

### v1.0.0 (Current)

**核心功能**
- ✅ 完整的词法分析器（支持Python缩进）
- ✅ 递归下降语法分析器
- ✅ 32种AST节点类型
- ✅ 18种运行时类型（PyObject体系）

**语言特性**
- ✅ 基础数据类型：int, float, str, bool, None
- ✅ 集合类型：list, dict, tuple
- ✅ 控制流：if/elif/else, while, for, break, continue
- ✅ 函数：def, return, 闭包
- ✅ 面向对象：class, 继承, 方法绑定
- ✅ 异常处理：try/except/finally, raise
- ✅ Lambda表达式
- ✅ 列表推导式
- ✅ 切片操作（list/str）
- ✅ 多重赋值/解包
- ✅ 字符串格式化 (str.format)
- ✅ 模块系统：import, from...import

**内置模块**
- ✅ math - 数学函数
- ✅ sys - 系统信息
- ✅ random - 随机数生成

**开发工具**
- ✅ REPL交互模式
- ✅ 文件执行模式
- ✅ 命令行代码模式 (-c)
- ✅ 调试模式（Token/AST可视化）

---

## 📝 许可证

本项目仅供 **学习和教育** 使用。

- ✅ 免费使用和修改
- ✅ 可用于学习和研究
- ❌ 不提供任何担保
- ❌ 不适用于生产环境

---

## 🚀 未来计划

### 短期目标

- [ ] 添加更多内置函数 (sorted, filter, map等)
- [ ] 支持更多魔术方法 (\_\_str\_\_, \_\_repr\_\_, \_\_add\_\_等)
- [ ] 完善错误提示信息
- [ ] 添加更多示例程序

### 中期目标

- [ ] 支持生成器 (yield)
- [ ] 支持装饰器 (@decorator)
- [ ] 支持with语句
- [ ] 支持*args和**kwargs
- [ ] 添加更多标准模块 (os, time, json等)

### 长期目标

- [ ] 字节码编译器
- [ ] 虚拟机执行引擎
- [ ] JIT编译优化
- [ ] 多线程支持
- [ ] 调试器 (Debugger)
- [ ] 性能分析工具 (Profiler)

---

<div align="center">

## ✨ 感谢使用 JPython！

**如果这个项目对你有帮助，欢迎 Star ⭐！**

[项目结构](#架构设计) • [快速开始](#快速开始) • [示例代码](#示例程序) • [常见问题](#常见问题-faq)

---

**Happy Coding!** 🚀🐍

<sub>构建于 Java | 灵感来自 Python | 致力于教育</sub>

</div>
