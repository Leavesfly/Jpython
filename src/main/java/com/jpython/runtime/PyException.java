package com.jpython.runtime;

/**
 * Python异常对象 - 运行时异常
 */
public class PyException extends PyObject {
    private final String exceptionType;
    private final String message;
    private String traceback;
    
    public PyException(String exceptionType, String message) {
        this.exceptionType = exceptionType;
        this.message = message;
        this.traceback = "";
    }
    
    public String getExceptionType() {
        return exceptionType;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setTraceback(String traceback) {
        this.traceback = traceback;
    }
    
    public String getTraceback() {
        return traceback;
    }
    
    @Override
    public String getTypeName() {
        return exceptionType;
    }
    
    @Override
    public boolean toBoolean() {
        return true;
    }
    
    @Override
    public String toStr() {
        if (traceback != null && !traceback.isEmpty()) {
            return traceback + "\n" + exceptionType + ": " + message;
        }
        return exceptionType + ": " + message;
    }
    
    /**
     * 创建标准异常
     */
    public static PyException typeError(String message) {
        return new PyException("TypeError", message);
    }
    
    public static PyException valueError(String message) {
        return new PyException("ValueError", message);
    }
    
    public static PyException nameError(String message) {
        return new PyException("NameError", message);
    }
    
    public static PyException attributeError(String message) {
        return new PyException("AttributeError", message);
    }
    
    public static PyException indexError(String message) {
        return new PyException("IndexError", message);
    }
    
    public static PyException keyError(String message) {
        return new PyException("KeyError", message);
    }
    
    public static PyException runtimeError(String message) {
        return new PyException("RuntimeError", message);
    }
    
    public static PyException zeroDivisionError(String message) {
        return new PyException("ZeroDivisionError", message);
    }
}
