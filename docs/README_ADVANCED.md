# JPython高级特性

## 已实现的高级特性

### 1. 异常处理 (try/except/finally)
```python
try:
    x = 10 / 0
except:
    print("捕获异常")
finally:
    print("清理代码")
```

### 2. Lambda表达式
```python
add = lambda x, y: x + y
square = lambda x: x * x
print(add(3, 5))  # 8
print(square(4))  # 16
```

### 3. 切片操作
```python
# 列表切片
numbers = [0, 1, 2, 3, 4, 5]
print(numbers[1:4])   # [1, 2, 3]
print(numbers[:3])    # [0, 1, 2]
print(numbers[::2])   # [0, 2, 4]

# 字符串切片
text = "Hello World"
print(text[0:5])    # "Hello"
print(text[6:])     # "World"
```

## 运行测试

```bash
# 编译项目
mvn clean package

# 运行基础测试
java -jar target/jpython-1.0.0-jar-with-dependencies.jar test_basic.py

# 运行导入测试
java -jar target/jpython-1.0.0-jar-with-dependencies.jar test_import.py

# 运行类测试
java -jar target/jpython-1.0.0-jar-with-dependencies.jar test_class.py

# 运行高级特性测试
java -jar target/jpython-1.0.0-jar-with-dependencies.jar test_advanced.py
```

## 技术实现

### 异常处理
- 创建PyException类表示Python异常
- 创建PythonException包装Java异常
- 在解释器中实现try/except/finally执行逻辑
- 支持异常类型匹配和变量绑定

### Lambda表达式
- 在Parser中添加lambda解析支持
- Lambda表达式编译为PyFunction对象
- 支持闭包捕获

### 切片操作
- 创建PySlice类表示切片对象
- 在Parser中识别切片语法(start:end:step)
- 为PyList和PyString实现getSlice方法
- 支持负索引和步长

## 新增文件

- `PyException.java` - Python异常对象
- `PythonException.java` - Java异常包装
- `PySlice.java` - 切片对象
- `test_advanced.py` - 高级特性测试

## 修改文件

- `SimpleParser.java` - 添加lambda和切片解析
- `SimpleInterpreter.java` - 实现异常处理、lambda执行、切片执行
- `PyCollections.java` - PyList添加getSlice方法
- `PyBasicTypes.java` - PyString添加getSlice方法
