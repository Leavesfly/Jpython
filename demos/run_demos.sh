#!/bin/bash
# JPython Demo 运行脚本

echo "=========================================="
echo "JPython Demo 演示程序"
echo "=========================================="
echo ""

# 检查jar文件是否存在
JAR_FILE="target/jpython-1.0.0-jar-with-dependencies.jar"

if [ ! -f "$JAR_FILE" ]; then
    echo "错误: 找不到 $JAR_FILE"
    echo "请先运行: mvn clean package"
    exit 1
fi

# Demo列表
demos=(
    "demo_calculator.py:计算器演示"
    "demo_algorithms.py:数据结构与算法"
    "demo_game.py:游戏系统演示"
    "demo_text_processing.py:文本处理"
    "demo_math.py:数学计算"
    "demo_comprehensive.py:综合演示"
)

# 显示菜单
show_menu() {
    echo ""
    echo "请选择要运行的Demo:"
    echo ""
    
    index=1
    for demo in "${demos[@]}"; do
        IFS=':' read -r file desc <<< "$demo"
        echo "  $index. $desc ($file)"
        index=$((index + 1))
    done
    
    echo "  7. 运行所有Demo"
    echo "  0. 退出"
    echo ""
}

# 运行单个demo
run_demo() {
    local file=$1
    local desc=$2
    
    echo ""
    echo "=========================================="
    echo "运行: $desc"
    echo "文件: $file"
    echo "=========================================="
    echo ""
    
    java -jar "$JAR_FILE" "demos/$file"
    
    echo ""
    echo "Demo运行完成!"
}

# 运行所有demo
run_all() {
    for demo in "${demos[@]}"; do
        IFS=':' read -r file desc <<< "$demo"
        run_demo "$file" "$desc"
        
        echo ""
        echo "按Enter继续下一个Demo..."
        read
    done
    
    echo ""
    echo "所有Demo运行完成!"
}

# 主循环
while true; do
    show_menu
    read -p "请输入选项 (0-7): " choice
    
    case $choice in
        0)
            echo "退出Demo程序。"
            exit 0
            ;;
        7)
            run_all
            ;;
        [1-6])
            demo_index=$((choice - 1))
            IFS=':' read -r file desc <<< "${demos[$demo_index]}"
            run_demo "$file" "$desc"
            ;;
        *)
            echo "无效选项，请重新选择。"
            ;;
    esac
done
