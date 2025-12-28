# JPython Demo 演示程序集

这个目录包含了一系列展示JPython功能的演示程序。

## 演示文件列表

### 1. demo_calculator.py - 计算器演示
展示基础计算功能：
- 简易四则运算
- 平均值计算
- 阶乘计算
- 条件判断

**运行方式：**
```bash
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_calculator.py
```

---

### 2. demo_algorithms.py - 数据结构与算法
包含经典数据结构和算法实现：
- **排序算法**：冒泡排序、快速排序
- **查找算法**：线性查找、二分查找
- **栈实现**：Push、Pop、Peek操作
- **队列实现**：Enqueue、Dequeue操作
- **链表实现**：单向链表的基本操作

**运行方式：**
```bash
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_algorithms.py
```

---

### 3. demo_game.py - 游戏系统演示
展示面向对象编程和游戏逻辑：
- **猜数字游戏**：简单的游戏流程
- **RPG角色系统**：
  - 角色基类（生命值、攻击、防御）
  - 战士类（怒气系统、强力攻击）
  - 法师类（魔法值、火球术）
  - 战斗模拟
- **状态机**：红绿灯状态转换模拟

**运行方式：**
```bash
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_game.py
```

---

### 4. demo_text_processing.py - 文本处理
字符串和文本处理功能：
- **文本统计**：字符计数、单词计数、词频统计
- **字符串操作**：反转、回文检测、空格移除
- **凯撒加密**：加密和解密算法
- **文本格式化**：标题化、居中对齐
- **模式匹配**：简单的通配符匹配

**运行方式：**
```bash
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_text_processing.py
```

---

### 5. demo_math.py - 数学计算
各种数学算法和计算：
- **数论**：最大公约数(GCD)、最小公倍数(LCM)、素数判定
- **数列**：斐波那契数列、等差数列、等比数列
- **统计学**：平均值、中位数、方差、标准差
- **矩阵运算**：加法、乘法、转置
- **组合数学**：阶乘、排列、组合、帕斯卡三角形

**运行方式：**
```bash
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_math.py
```

---

### 6. demo_comprehensive.py - 综合演示
全面展示JPython的各项功能：
- 基础语法（变量、类型、集合）
- 控制流（条件、循环）
- 函数式编程（Lambda、高阶函数、列表推导式）
- 面向对象（类、继承、多态）
- 异常处理（try/except/finally）
- 自定义数据结构（最小堆）
- 经典算法（背包问题、最短路径）
- 实用工具（进制转换、格式化）

**运行方式：**
```bash
java -jar target/jpython-1.0.0-jar-with-dependencies.jar demos/demo_comprehensive.py
```

---

## 快速运行所有Demo

```bash
#!/bin/bash
# run_all_demos.sh

echo "Running all JPython demos..."
echo ""

demos=(
    "demo_calculator.py"
    "demo_algorithms.py"
    "demo_game.py"
    "demo_text_processing.py"
    "demo_math.py"
    "demo_comprehensive.py"
)

for demo in "${demos[@]}"
do
    echo "=========================================="
    echo "Running: $demo"
    echo "=========================================="
    java -jar target/jpython-1.0.0-jar-with-dependencies.jar "demos/$demo"
    echo ""
    echo "Press Enter to continue..."
    read
done

echo "All demos completed!"
```

## 学习路径建议

1. **初学者**：按顺序运行
   - demo_calculator.py（基础）
   - demo_text_processing.py（字符串处理）
   - demo_math.py（数学计算）

2. **进阶学习**：
   - demo_algorithms.py（数据结构与算法）
   - demo_game.py（面向对象设计）

3. **综合应用**：
   - demo_comprehensive.py（所有特性展示）

## 修改和扩展

所有demo都是标准的Python代码，你可以：
- 修改参数查看不同结果
- 添加新的功能函数
- 组合不同demo的代码
- 创建自己的演示程序

## 注意事项

- 确保已经构建了JPython项目：`mvn clean package`
- 所有demo都是自包含的，无需额外依赖
- 代码中包含详细注释，便于理解
- 某些高级Python特性可能不支持，请参考主README.md

---

**Happy Learning with JPython!** 🚀
