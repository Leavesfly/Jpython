# 测试切片功能

print("=== 测试列表切片 ===")
lst = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9]
print("原列表:", lst)

print("lst[2:5] =", lst[2:5])
print("lst[:4] =", lst[:4])
print("lst[5:] =", lst[5:])
print("lst[::2] =", lst[::2])
print("lst[1::2] =", lst[1::2])
print("lst[::-1] =", lst[::-1])

print()

print("=== 测试字符串切片 ===")
s = "Hello, Python!"
print("原字符串:", s)

print("s[0:5] =", s[0:5])
print("s[7:] =", s[7:])
print("s[:5] =", s[:5])
print("s[::2] =", s[::2])
print("s[::-1] =", s[::-1])

print()

print("=== 测试负索引切片 ===")
lst2 = [10, 20, 30, 40, 50]
print("列表:", lst2)
print("lst2[-3:] =", lst2[-3:])
print("lst2[:-2] =", lst2[:-2])
print("lst2[-4:-1] =", lst2[-4:-1])

print()

print("=== 切片测试完成 ===")
