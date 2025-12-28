package com.jpython.runtime;

/**
 * Python对象基类 - 所有Python值都是PyObject
 */
public abstract class PyObject {
    /**
     * 获取Python类型名
     */
    public abstract String getTypeName();
    
    /**
     * 转换为布尔值
     */
    public abstract boolean toBoolean();
    
    /**
     * 转换为字符串（用于print）
     */
    public abstract String toStr();
    
    /**
     * 转换为表示形式（用于repr）
     */
    public String toRepr() {
        return toStr();
    }
    
    /**
     * 比较相等
     */
    public boolean eq(PyObject other) {
        return this == other;
    }
    
    /**
     * 比较不等
     */
    public boolean ne(PyObject other) {
        return !eq(other);
    }
    
    /**
     * 小于
     */
    public boolean lt(PyObject other) {
        throw new RuntimeException("'<' not supported between " + getTypeName() + " and " + other.getTypeName());
    }
    
    /**
     * 小于等于
     */
    public boolean le(PyObject other) {
        return lt(other) || eq(other);
    }
    
    /**
     * 大于
     */
    public boolean gt(PyObject other) {
        throw new RuntimeException("'>' not supported between " + getTypeName() + " and " + other.getTypeName());
    }
    
    /**
     * 大于等于
     */
    public boolean ge(PyObject other) {
        return gt(other) || eq(other);
    }
    
    /**
     * 加法
     */
    public PyObject add(PyObject other) {
        throw new RuntimeException("unsupported operand type(s) for +: '" + getTypeName() + "' and '" + other.getTypeName() + "'");
    }
    
    /**
     * 减法
     */
    public PyObject sub(PyObject other) {
        throw new RuntimeException("unsupported operand type(s) for -: '" + getTypeName() + "' and '" + other.getTypeName() + "'");
    }
    
    /**
     * 乘法
     */
    public PyObject mul(PyObject other) {
        throw new RuntimeException("unsupported operand type(s) for *: '" + getTypeName() + "' and '" + other.getTypeName() + "'");
    }
    
    /**
     * 除法
     */
    public PyObject div(PyObject other) {
        throw new RuntimeException("unsupported operand type(s) for /: '" + getTypeName() + "' and '" + other.getTypeName() + "'");
    }
    
    /**
     * 整除
     */
    public PyObject floorDiv(PyObject other) {
        throw new RuntimeException("unsupported operand type(s) for //: '" + getTypeName() + "' and '" + other.getTypeName() + "'");
    }
    
    /**
     * 取模
     */
    public PyObject mod(PyObject other) {
        throw new RuntimeException("unsupported operand type(s) for %: '" + getTypeName() + "' and '" + other.getTypeName() + "'");
    }
    
    /**
     * 幂运算
     */
    public PyObject pow(PyObject other) {
        throw new RuntimeException("unsupported operand type(s) for **: '" + getTypeName() + "' and '" + other.getTypeName() + "'");
    }
    
    /**
     * 一元正号
     */
    public PyObject pos() {
        throw new RuntimeException("bad operand type for unary +: '" + getTypeName() + "'");
    }
    
    /**
     * 一元负号
     */
    public PyObject neg() {
        throw new RuntimeException("bad operand type for unary -: '" + getTypeName() + "'");
    }
    
    /**
     * 获取属性
     */
    public PyObject getAttribute(String name) {
        throw new RuntimeException("'" + getTypeName() + "' object has no attribute '" + name + "'");
    }
    
    /**
     * 设置属性
     */
    public void setAttribute(String name, PyObject value) {
        throw new RuntimeException("'" + getTypeName() + "' object has no attribute '" + name + "'");
    }
    
    /**
     * 获取长度
     */
    public int length() {
        throw new RuntimeException("object of type '" + getTypeName() + "' has no len()");
    }
    
    /**
     * 索引访问
     */
    public PyObject getItem(PyObject key) {
        throw new RuntimeException("'" + getTypeName() + "' object is not subscriptable");
    }
    
    /**
     * 索引赋值
     */
    public void setItem(PyObject key, PyObject value) {
        throw new RuntimeException("'" + getTypeName() + "' object does not support item assignment");
    }
    
    /**
     * 可调用检查
     */
    public boolean isCallable() {
        return false;
    }
    
    /**
     * 调用
     */
    public PyObject call(PyObject... args) {
        throw new RuntimeException("'" + getTypeName() + "' object is not callable");
    }
    
    /**
     * 迭代器支持
     */
    public PyIterator getIterator() {
        throw new RuntimeException("'" + getTypeName() + "' object is not iterable");
    }
    
    @Override
    public String toString() {
        return toStr();
    }
}
