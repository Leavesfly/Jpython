# 测试模块系统
print("=== 测试import ===")
import mymath
print("mymath.add(3, 5) =", mymath.add(3, 5))
print("mymath.multiply(4, 6) =", mymath.multiply(4, 6))
print("mymath.PI =", mymath.PI)
print("mymath.factorial(5) =", mymath.factorial(5))

print()
print("=== 测试from...import ===")
from mymath import add, PI
print("add(10, 20) =", add(10, 20))
print("PI =", PI)

print()
print("=== 测试__name__ ===")
print("Current __name__ =", __name__)
