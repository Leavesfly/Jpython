package com.jpython.runtime;

/**
 * Python迭代器接口
 */
public interface PyIterator {
    /**
     * 是否还有下一个元素
     */
    boolean hasNext();
    
    /**
     * 获取下一个元素
     */
    PyObject next();
}
