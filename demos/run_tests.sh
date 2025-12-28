#!/bin/bash
# 快速启动脚本

echo "编译JPython..."
mvn clean compile 2>&1 | grep -E "(ERROR|BUILD|SUCCESS)" 

if [ $? -eq 0 ]; then
    echo ""
    echo "运行测试..."
    echo ""
    echo "=== 测试基础功能 ==="
    mvn exec:java -Dexec.mainClass="com.jpython.JPython" -Dexec.args="test_basic.py" -q
    
    echo ""
    echo "=== 测试模块导入 ==="
    mvn exec:java -Dexec.mainClass="com.jpython.JPython" -Dexec.args="test_import.py" -q
    
    echo ""
    echo "=== 测试类和对象 ==="
    mvn exec:java -Dexec.mainClass="com.jpython.JPython" -Dexec.args="test_class.py" -q
fi
