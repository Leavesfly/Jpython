# 文本处理演示

print("=== 文本统计分析 ===")
print()

text = "Python is a great programming language. Python is easy to learn and Python is powerful."

# 单词计数
def word_count(text):
    words = text.split(" ")
    return len(words)

# 字符计数
def char_count(text):
    return len(text)

# 统计特定单词出现次数
def count_word(text, target):
    words = text.split(" ")
    count = 0
    for word in words:
        # 移除标点符号
        clean_word = ""
        for c in word:
            if c not in ".,!?;:":
                clean_word = clean_word + c
        if clean_word == target:
            count = count + 1
    return count

print("文本:", text)
print()
print("总字符数:", char_count(text))
print("总单词数:", word_count(text))
print("Python出现次数:", count_word(text, "Python"))

print()
print("=== 字符串操作 ===")
print()

# 反转字符串
def reverse_string(s):
    result = ""
    for i in range(len(s) - 1, -1, -1):
        result = result + s[i]
    return result

# 判断回文
def is_palindrome(s):
    return s == reverse_string(s)

# 移除空格
def remove_spaces(s):
    result = ""
    for c in s:
        if c != " ":
            result = result + c
    return result

test_str = "hello"
print("原字符串:", test_str)
print("反转后:", reverse_string(test_str))

palindromes = ["racecar", "hello", "madam", "python"]
print()
print("回文检测:")
for word in palindromes:
    if is_palindrome(word):
        print(word, "是回文")
    else:
        print(word, "不是回文")

print()
print("=== 密码学演示 - 凯撒加密 ===")
print()

def caesar_cipher(text, shift):
    result = ""
    for char in text:
        # 只加密字母
        if char >= "a" and char <= "z":
            # 小写字母
            pos = ord(char) - ord("a")
            new_pos = (pos + shift) % 26
            result = result + chr(ord("a") + new_pos)
        elif char >= "A" and char <= "Z":
            # 大写字母
            pos = ord(char) - ord("A")
            new_pos = (pos + shift) % 26
            result = result + chr(ord("A") + new_pos)
        else:
            # 非字母字符保持不变
            result = result + char
    return result

def caesar_decipher(text, shift):
    return caesar_cipher(text, 26 - shift)

original = "Hello World"
shift = 3
encrypted = caesar_cipher(original, shift)
decrypted = caesar_decipher(encrypted, shift)

print("原文:", original)
print("密钥:", shift)
print("加密:", encrypted)
print("解密:", decrypted)

print()
print("=== 文本格式化 ===")
print()

# 标题化 (首字母大写)
def title_case(text):
    words = text.split(" ")
    result = []
    for word in words:
        if len(word) > 0:
            first = word[0]
            # 转换为大写
            if first >= "a" and first <= "z":
                first = chr(ord(first) - 32)
            rest = ""
            for i in range(1, len(word)):
                rest = rest + word[i]
            result.append(first + rest)
    
    final = ""
    for i in range(len(result)):
        final = final + result[i]
        if i < len(result) - 1:
            final = final + " "
    return final

# 居中对齐
def center_text(text, width):
    if len(text) >= width:
        return text
    padding = width - len(text)
    left_pad = padding // 2
    right_pad = padding - left_pad
    result = ""
    for i in range(left_pad):
        result = result + " "
    result = result + text
    for i in range(right_pad):
        result = result + " "
    return result

text1 = "hello world from jpython"
print("原文:", text1)
print("标题化:", title_case(text1))
print()

print("居中对齐演示:")
lines = ["JPython", "Text", "Demo"]
for line in lines:
    print("|" + center_text(line, 20) + "|")

print()
print("=== 模式匹配 (简单实现) ===")
print()

# 简单的通配符匹配
def simple_match(text, pattern):
    # 只支持 * (任意字符)
    if pattern == "*":
        return True
    
    if "*" not in pattern:
        return text == pattern
    
    # 简化版：只处理前缀和后缀
    if pattern[0] == "*":
        suffix = pattern[1:]
        if len(text) >= len(suffix):
            return text[len(text) - len(suffix):] == suffix
    elif pattern[len(pattern) - 1] == "*":
        prefix = pattern[:len(pattern) - 1]
        if len(text) >= len(prefix):
            return text[:len(prefix)] == prefix
    
    return False

tests = [
    ("hello.py", "*.py"),
    ("test.txt", "*.py"),
    ("script.py", "*.py"),
    ("readme.md", "readme*")
]

print("文件名匹配:")
for filename, pattern in tests:
    if simple_match(filename, pattern):
        print(filename, "匹配", pattern)
    else:
        print(filename, "不匹配", pattern)
