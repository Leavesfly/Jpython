# 数据结构和算法演示

print("=== 排序算法演示 ===")
print()

# 冒泡排序
def bubble_sort(arr):
    n = len(arr)
    result = []
    for item in arr:
        result.append(item)
    
    for i in range(n):
        for j in range(0, n - i - 1):
            if result[j] > result[j + 1]:
                temp = result[j]
                result[j] = result[j + 1]
                result[j + 1] = temp
    return result

# 快速排序
def quicksort(arr):
    if len(arr) <= 1:
        return arr
    pivot = arr[len(arr) // 2]
    left = [x for x in arr if x < pivot]
    middle = [x for x in arr if x == pivot]
    right = [x for x in arr if x > pivot]
    return quicksort(left) + middle + quicksort(right)

# 测试数据
data = [64, 34, 25, 12, 22, 11, 90, 88, 45, 50]
print("原始数据:", data)
print()

print("冒泡排序结果:", bubble_sort(data))
print("快速排序结果:", quicksort(data))

print()
print("=== 查找算法演示 ===")
print()

# 线性查找
def linear_search(arr, target):
    for i in range(len(arr)):
        if arr[i] == target:
            return i
    return -1

# 二分查找
def binary_search(arr, target):
    left = 0
    right = len(arr) - 1
    
    while left <= right:
        mid = (left + right) // 2
        if arr[mid] == target:
            return mid
        elif arr[mid] < target:
            left = mid + 1
        else:
            right = mid - 1
    return -1

sorted_data = quicksort(data)
target = 45

print("有序数组:", sorted_data)
print("查找目标:", target)
print("线性查找索引:", linear_search(sorted_data, target))
print("二分查找索引:", binary_search(sorted_data, target))

print()
print("=== 栈和队列模拟 ===")
print()

# 栈实现
class Stack:
    def __init__(self):
        self.items = []
    
    def push(self, item):
        self.items.append(item)
    
    def pop(self):
        if len(self.items) > 0:
            return self.items.pop()
        return None
    
    def peek(self):
        if len(self.items) > 0:
            return self.items[len(self.items) - 1]
        return None
    
    def is_empty(self):
        return len(self.items) == 0
    
    def size(self):
        return len(self.items)

stack = Stack()
print("入栈: 10, 20, 30")
stack.push(10)
stack.push(20)
stack.push(30)
print("栈顶元素:", stack.peek())
print("出栈:", stack.pop())
print("当前栈大小:", stack.size())

# 队列实现
class Queue:
    def __init__(self):
        self.items = []
    
    def enqueue(self, item):
        self.items.append(item)
    
    def dequeue(self):
        if len(self.items) > 0:
            first = self.items[0]
            self.items = self.items[1:]
            return first
        return None
    
    def is_empty(self):
        return len(self.items) == 0
    
    def size(self):
        return len(self.items)

print()
queue = Queue()
print("入队: A, B, C")
queue.enqueue("A")
queue.enqueue("B")
queue.enqueue("C")
print("出队:", queue.dequeue())
print("当前队列大小:", queue.size())

print()
print("=== 链表模拟 ===")
print()

class Node:
    def __init__(self, data):
        self.data = data
        self.next = None

class LinkedList:
    def __init__(self):
        self.head = None
    
    def append(self, data):
        new_node = Node(data)
        if self.head is None:
            self.head = new_node
            return
        
        current = self.head
        while current.next is not None:
            current = current.next
        current.next = new_node
    
    def display(self):
        elements = []
        current = self.head
        while current is not None:
            elements.append(current.data)
            current = current.next
        return elements

llist = LinkedList()
llist.append(1)
llist.append(2)
llist.append(3)
llist.append(4)
print("链表元素:", llist.display())
