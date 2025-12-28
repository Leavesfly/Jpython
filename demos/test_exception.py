# 测试异常处理功能

print("=== 测试1: 基本的try-except ===")
try:
    print("尝试执行可能出错的代码")
    x = 10
    y = 0
    # 这里应该抛出异常
    raise "ZeroDivisionError"
except:
    print("捕获到异常！")

print()

print("=== 测试2: 带异常类型的except ===")
try:
    print("再次尝试")
    raise "ValueError"
except ValueError:
    print("捕获到ValueError")

print()

print("=== 测试3: 带变量的except ===")
try:
    raise "自定义错误信息"
except Exception as e:
    print("捕获到异常:", e)

print()

print("=== 测试4: finally块 ===")
try:
    print("try块中的代码")
    x = 100
finally:
    print("finally块总是会执行")

print()

print("=== 测试5: try-except-finally组合 ===")
try:
    print("尝试执行")
    raise "TestError"
except:
    print("异常被捕获")
finally:
    print("清理资源")

print()

print("=== 测试6: 多个except子句 ===")
def test_exception(error_type):
    try:
        if error_type == 1:
            raise "ValueError"
        elif error_type == 2:
            raise "TypeError"
        else:
            raise "RuntimeError"
    except ValueError:
        print("处理ValueError")
    except TypeError:
        print("处理TypeError")
    except:
        print("处理其他异常")

test_exception(1)
test_exception(2)
test_exception(3)

print()

print("=== 测试7: 嵌套的try-except ===")
try:
    print("外层try")
    try:
        print("内层try")
        raise "InnerError"
    except:
        print("内层except捕获")
    print("外层try继续执行")
except:
    print("外层except")

print()

print("=== 测试完成 ===")
