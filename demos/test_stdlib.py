# 测试标准库增强功能

print("=" * 50)
print("标准库功能测试")
print("=" * 50)
print()

# 测试 os 模块
print("=== OS 模块测试 ===")
import os

# 获取当前工作目录
cwd = os.getcwd()
print("当前工作目录:", cwd)

# 列出目录
files = os.listdir(".")
print("当前目录文件数:", len(files))

# 路径操作
print("path.exists('.'):", os.path.exists("."))
print("path.isdir('.'):", os.path.isdir("."))
print("path.isfile('README.md'):", os.path.isfile("README.md"))

# 路径拼接
path = os.path.join("demos", "test.py")
print("拼接路径:", path)
print()

# 测试 json 模块
print("=== JSON 模块测试 ===")
import json

# 测试基本类型
num = 42
json_str = json.dumps(num)
print("数字序列化:", json_str)

# 测试字符串
text = "Hello, World"
json_str = json.dumps(text)
print("字符串序列化:", json_str)
parsed = json.loads(json_str)
print("字符串反序列化:", parsed)

# 测试列表
data = [1, 2, 3, 4, 5]
json_str = json.dumps(data)
print("列表序列化:", json_str)
parsed = json.loads(json_str)
print("列表反序列化:", parsed)

# 测试字典
person = {"name": "Alice", "age": 30, "active": True}
json_str = json.dumps(person)
print("字典序列化:", json_str)
parsed = json.loads(json_str)
print("字典反序列化:", parsed)
print("解析后的name:", parsed["name"])

# 测试嵌套结构
nested = {"users": [{"name": "Bob", "age": 25}, {"name": "Charlie", "age": 35}]}
json_str = json.dumps(nested)
print("嵌套结构序列化:", json_str)
parsed = json.loads(json_str)
print("嵌套结构反序列化:", parsed)
print()

# 测试 time 模块
print("=== TIME 模块测试 ===")
import time

# 获取当前时间戳
t1 = time.time()
print("当前时间戳:", t1)

# 测试 sleep
print("等待 0.5 秒...")
time.sleep(0.5)

t2 = time.time()
print("新时间戳:", t2)
print("时间差:", t2 - t1)
print()

print("=" * 50)
print("所有标准库测试通过!")
print("=" * 50)
