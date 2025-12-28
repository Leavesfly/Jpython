package com.jpython.exception;

import com.jpython.runtime.PyException;

/**
 * Java异常包装器 - 用于在解释器中传播Python异常
 */
public class PythonException extends RuntimeException {
    private final PyException pyException;
    
    public PythonException(PyException pyException) {
        super(pyException.toStr());
        this.pyException = pyException;
    }
    
    public PyException getPyException() {
        return pyException;
    }
    
    public String getExceptionType() {
        return pyException.getExceptionType();
    }
    
    public boolean matches(String exceptionType) {
        if (exceptionType == null) {
            return true; // 匹配所有异常
        }
        return pyException.getExceptionType().equals(exceptionType);
    }
}
