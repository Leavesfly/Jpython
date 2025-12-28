# 测试包结构
print("=== 测试包导入 ===")
import mypackage
print("mypackage.version =", mypackage.version)
print("mypackage.greet('World') =", mypackage.greet("World"))

print()
print("=== 测试子模块导入 ===")
import mypackage.utils
print("mypackage.utils.double(5) =", mypackage.utils.double(5))
print("mypackage.utils.triple(7) =", mypackage.utils.triple(7))

