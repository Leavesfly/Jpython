package com.jpython.runtime;

/**
 * Python Integer类型
 */
public class PyInteger extends PyObject {
    private final long value;
    
    public PyInteger(long value) {
        this.value = value;
    }
    
    public long getValue() {
        return value;
    }
    
    @Override
    public String getTypeName() {
        return "int";
    }
    
    @Override
    public boolean toBoolean() {
        return value != 0;
    }
    
    @Override
    public String toStr() {
        return String.valueOf(value);
    }
    
    @Override
    public boolean eq(PyObject other) {
        if (other instanceof PyInteger) {
            return value == ((PyInteger) other).value;
        }
        if (other instanceof PyFloat) {
            return value == ((PyFloat) other).getValue();
        }
        return false;
    }
    
    @Override
    public boolean lt(PyObject other) {
        if (other instanceof PyInteger) {
            return value < ((PyInteger) other).value;
        }
        if (other instanceof PyFloat) {
            return value < ((PyFloat) other).getValue();
        }
        return super.lt(other);
    }
    
    @Override
    public boolean gt(PyObject other) {
        if (other instanceof PyInteger) {
            return value > ((PyInteger) other).value;
        }
        if (other instanceof PyFloat) {
            return value > ((PyFloat) other).getValue();
        }
        return super.gt(other);
    }
    
    @Override
    public PyObject add(PyObject other) {
        if (other instanceof PyInteger) {
            return new PyInteger(value + ((PyInteger) other).value);
        }
        if (other instanceof PyFloat) {
            return new PyFloat(value + ((PyFloat) other).getValue());
        }
        return super.add(other);
    }
    
    @Override
    public PyObject sub(PyObject other) {
        if (other instanceof PyInteger) {
            return new PyInteger(value - ((PyInteger) other).value);
        }
        if (other instanceof PyFloat) {
            return new PyFloat(value - ((PyFloat) other).getValue());
        }
        return super.sub(other);
    }
    
    @Override
    public PyObject mul(PyObject other) {
        if (other instanceof PyInteger) {
            return new PyInteger(value * ((PyInteger) other).value);
        }
        if (other instanceof PyFloat) {
            return new PyFloat(value * ((PyFloat) other).getValue());
        }
        if (other instanceof PyString) {
            return ((PyString) other).mul(this);
        }
        return super.mul(other);
    }
    
    @Override
    public PyObject div(PyObject other) {
        if (other instanceof PyInteger) {
            return new PyFloat((double) value / ((PyInteger) other).value);
        }
        if (other instanceof PyFloat) {
            return new PyFloat(value / ((PyFloat) other).getValue());
        }
        return super.div(other);
    }
    
    @Override
    public PyObject floorDiv(PyObject other) {
        if (other instanceof PyInteger) {
            return new PyInteger(value / ((PyInteger) other).value);
        }
        if (other instanceof PyFloat) {
            return new PyInteger((long) (value / ((PyFloat) other).getValue()));
        }
        return super.floorDiv(other);
    }
    
    @Override
    public PyObject mod(PyObject other) {
        if (other instanceof PyInteger) {
            return new PyInteger(value % ((PyInteger) other).value);
        }
        if (other instanceof PyFloat) {
            return new PyFloat(value % ((PyFloat) other).getValue());
        }
        return super.mod(other);
    }
    
    @Override
    public PyObject pow(PyObject other) {
        if (other instanceof PyInteger) {
            return new PyFloat(Math.pow(value, ((PyInteger) other).value));
        }
        if (other instanceof PyFloat) {
            return new PyFloat(Math.pow(value, ((PyFloat) other).getValue()));
        }
        return super.pow(other);
    }
    
    @Override
    public PyObject pos() {
        return this;
    }
    
    @Override
    public PyObject neg() {
        return new PyInteger(-value);
    }
}
