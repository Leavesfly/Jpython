# JPython - Java实现的Python解释器

## 项目概述

这是一个用Java实现的功能完整的Python解释器，能够解析和执行Python代码文件。项目采用Maven构建，基于Java 11，使用经典的解释器架构设计。

## 项目结构

```
jpython/
├── pom.xml                          # Maven配置文件
├── src/
│   └── main/
│       └── java/
│           └── com/jpython/
│               ├── JPython.java                    # 主入口类
│               ├── exception/
│               │   └── JPythonException.java       # 异常基类
│               ├── lexer/                          # 词法分析器
│               │   ├── Token.java                  # Token类
│               │   ├── TokenType.java              # Token类型枚举
│               │   └── Lexer.java                  # 词法分析器核心
│               ├── parser/                         # 语法分析器
│               │   ├── SimpleParser.java           # 递归下降解析器
│               │   └── ast/                        # 抽象语法树定义
│               │       ├── ASTNode.java            # AST节点基类
│               │       ├── Expression.java         # 表达式基类
│               │       ├── Statement.java          # 语句基类
│               │       ├── ASTVisitor.java         # 访问者接口
│               │       ├── Literals.java           # 字面量节点
│               │       ├── Operators.java          # 运算符节点
│               │       └── Statements.java         # 语句节点
│               ├── runtime/                        # 运行时类型系统
│               │   ├── PyObject.java               # Python对象基类
│               │   ├── PyIterator.java             # 迭代器接口
│               │   ├── PyBasicTypes.java           # 基础类型
│               │   │   ├── PyNone                  # None类型
│               │   │   ├── PyBool                  # 布尔类型
│               │   │   ├── PyInteger               # 整数类型
│               │   │   ├── PyFloat                 # 浮点数类型
│               │   │   └── PyString                # 字符串类型
│               │   ├── PyCollections.java          # 集合类型
│               │   │   ├── PyList                  # 列表类型
│               │   │   ├── PyDict                  # 字典类型
│               │   │   └── PyTuple                 # 元组类型
│               │   └── PyFunction.java             # 函数类型
│               │       ├── PyFunction              # 用户定义函数
│               │       └── PyBuiltinFunction       # 内置函数
│               └── interpreter/                    # 解释器核心
│                   ├── Environment.java            # 作用域管理
│                   └── SimpleInterpreter.java      # 解释器执行引擎
└── test_basic.py                    # 测试用例
```

## 核心架构

### 1. 词法分析 (Lexer)

- **功能**: 将Python源代码转换为Token流
- **特点**:
  - 支持Python缩进敏感语法（INDENT/DEDENT）
  - 识别所有Python关键字
  - 支持字符串、数字、标识符等字面量
  - 处理注释和空行

### 2. 语法分析 (Parser)

- **技术**: 递归下降解析
- **输出**: 抽象语法树(AST)
- **支持语法**:
  - 表达式: 算术、逻辑、比较运算
  - 语句: 赋值、if/elif/else、while、for
  - 函数定义和调用
  - 列表、字典、元组字面量

### 3. 运行时类型系统

- **设计**: 所有Python值都是PyObject
- **类型层次**:
  ```
  PyObject (抽象基类)
  ├── PyNone
  ├── PyBool
  ├── PyInteger
  ├── PyFloat
  ├── PyString
  ├── PyList
  ├── PyDict
  ├── PyTuple
  └── PyFunction
      ├── PyFunction (用户定义)
      └── PyBuiltinFunction (内置)
  ```

### 4. 解释器执行引擎

- **模式**: 访问者模式遍历AST
- **作用域**: 词法作用域，支持闭包
- **控制流**: return、break、continue

## 已实现功能

### ✅ 基础功能
- [x] 基本数据类型: int, float, str, bool, None
- [x] 变量赋值和引用
- [x] 算术运算: +, -, *, /, //, %, **
- [x] 比较运算: ==, !=, <, >, <=, >=
- [x] 逻辑运算: and, or, not
- [x] 字符串拼接和重复

### ✅ 控制流
- [x] if/elif/else条件语句
- [x] while循环
- [x] for...in循环
- [x] break和continue
- [x] return语句

### ✅ 数据结构
- [x] List列表（创建、访问、修改）
- [x] Dict字典（创建、访问、修改）
- [x] Tuple元组（创建、访问）
- [x] 迭代器支持

### ✅ 函数
- [x] 函数定义(def)
- [x] 函数调用
- [x] 参数传递
- [x] 返回值
- [x] 闭包支持

### ✅ 内置函数
- [x] print() - 打印输出
- [x] len() - 获取长度
- [x] range() - 生成数字序列
- [x] type() - 获取类型
- [x] str(), int(), float() - 类型转换

## 暂未实现功能

### ⚠️ 待实现
- [ ] 类和对象系统(class)
- [ ] 继承和多态
- [ ] 模块导入系统(import)
- [ ] 异常处理(try/except/finally)
- [ ] 列表推导式
- [ ] Lambda表达式
- [ ] 切片操作
- [ ] 装饰器
- [ ] 生成器(yield)
- [ ] with语句

### ⚠️ 内置模块
- [ ] math - 数学函数
- [ ] sys - 系统信息
- [ ] random - 随机数
- [ ] os - 操作系统接口

## 编译和运行

### 编译项目

```bash
cd /Users/yefei.yf/QoderCLI/Jpython
mvn clean package
```

### 运行Python文件

```bash
# 方式1: 使用Maven
mvn exec:java -Dexec.mainClass="com.jpython.JPython" -Dexec.args="test_basic.py"

# 方式2: 使用JAR包
java -jar target/jpython-1.0.0-jar-with-dependencies.jar test_basic.py

# 方式3: 执行代码字符串
java -jar target/jpython-1.0.0-jar-with-dependencies.jar -c "print('Hello, World!')"
```

### 调试模式

```bash
# 显示Token流
DEBUG_TOKENS=1 java -jar target/jpython-1.0.0-jar-with-dependencies.jar test.py

# 显示AST
DEBUG_AST=1 java -jar target/jpython-1.0.0-jar-with-dependencies.jar test.py
```

## 示例代码

### 示例1: 斐波那契数列

```python
def fibonacci(n):
    if n <= 1:
        return n
    return fibonacci(n - 1) + fibonacci(n - 2)

for i in range(10):
    print("fib(" + str(i) + ") =", fibonacci(i))
```

### 示例2: 列表操作

```python
numbers = [1, 2, 3, 4, 5]
print("Numbers:", numbers)
print("Length:", len(numbers))
print("First:", numbers[0])

sum = 0
for num in numbers:
    sum = sum + num
print("Sum:", sum)
```

### 示例3: 条件判断

```python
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
```

## 技术亮点

1. **缩进敏感**: 正确处理Python的缩进语法，使用INDENT/DEDENT token
2. **访问者模式**: 清晰的AST遍历和执行
3. **类型系统**: 统一的PyObject接口，支持运算符重载
4. **作用域管理**: 环境链实现词法作用域和闭包
5. **迭代器协议**: 统一的迭代器接口，支持for循环

## 扩展指南

### 添加新的内置函数

在`SimpleInterpreter.setupBuiltins()`中添加:

```java
globalEnv.define("abs", new PyBuiltinFunction("abs", args -> {
    if (args.length != 1) {
        throw new RuntimeException("abs() takes exactly one argument");
    }
    if (args[0] instanceof PyInteger) {
        return new PyInteger(Math.abs(((PyInteger) args[0]).getValue()));
    }
    // 处理其他类型...
}));
```

### 添加新的运算符

1. 在`TokenType`中添加token类型
2. 在`Lexer`中添加识别逻辑
3. 在`BinaryOp.Operator`中添加运算符
4. 在`SimpleInterpreter.visitBinaryOp()`中添加执行逻辑

### 添加新的语句类型

1. 在`ast`包中创建新的Statement子类
2. 在`ASTVisitor`接口中添加对应的visit方法
3. 在`SimpleParser`中添加解析逻辑
4. 在`SimpleInterpreter`中实现执行逻辑

## 已知限制

1. **Java可见性限制**: 由于Java要求每个文件只能有一个public类，部分AST节点和runtime类型需要在同一包内访问
2. **错误处理**: 当前错误信息较简单，未包含详细的行号和调用栈
3. **性能**: 作为解释器，执行速度较慢，未做任何优化
4. **标准库**: 未实现Python标准库，功能有限

## 后续改进方向

1. **完善类和对象系统**: 实现class、继承、super等
2. **模块系统**: 实现import和package机制
3. **异常处理**: 完整的try/except/finally支持
4. **性能优化**: 字节码编译、JIT等
5. **标准库**: 实现常用的Python标准库模块
6. **REPL**: 交互式解释器
7. **调试器**: 支持断点、单步执行等

## 总结

这是一个功能基本完整的Python解释器实现，展示了解释器的核心原理和架构。虽然还有很多Python特性未实现，但已经能够运行基本的Python程序，包括函数、循环、条件判断等核心功能。

对于Java开发者来说，这个项目很好地展示了：
- 编译原理的实际应用（词法分析、语法分析）
- 设计模式的使用（访问者模式）
- 类型系统的设计
- 作用域和闭包的实现

项目代码结构清晰，易于扩展，可以作为学习解释器实现的良好起点。
