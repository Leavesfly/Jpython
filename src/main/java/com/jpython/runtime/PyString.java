package com.jpython.runtime;

/**
 * Python String类型
 */
public class PyString extends PyObject {
    private final String value;
    
    public PyString(String value) {
        this.value = value;
    }
    
    public String getValue() {
        return value;
    }
    
    @Override
    public String getTypeName() {
        return "str";
    }
    
    @Override
    public boolean toBoolean() {
        return !value.isEmpty();
    }
    
    @Override
    public String toStr() {
        return value;
    }
    
    @Override
    public String toRepr() {
        return "'" + value + "'";
    }
    
    @Override
    public boolean eq(PyObject other) {
        if (other instanceof PyString) {
            return value.equals(((PyString) other).value);
        }
        return false;
    }
    
    @Override
    public boolean lt(PyObject other) {
        if (other instanceof PyString) {
            return value.compareTo(((PyString) other).value) < 0;
        }
        return super.lt(other);
    }
    
    @Override
    public boolean gt(PyObject other) {
        if (other instanceof PyString) {
            return value.compareTo(((PyString) other).value) > 0;
        }
        return super.gt(other);
    }
    
    @Override
    public PyObject add(PyObject other) {
        if (other instanceof PyString) {
            return new PyString(value + ((PyString) other).value);
        }
        return super.add(other);
    }
    
    @Override
    public PyObject mul(PyObject other) {
        if (other instanceof PyInteger) {
            int times = (int) ((PyInteger) other).getValue();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < times; i++) {
                sb.append(value);
            }
            return new PyString(sb.toString());
        }
        return super.mul(other);
    }
    
    public PyString format(PyObject... args) {
        String result = value;
        for (int i = 0; i < args.length; i++) {
            result = result.replace("{}", args[i].toStr());
        }
        return new PyString(result);
    }
    
    @Override
    public int length() {
        return value.length();
    }
    
    @Override
    public PyObject getItem(PyObject key) {
        if (key instanceof PyInteger) {
            int index = (int) ((PyInteger) key).getValue();
            if (index < 0) {
                index += value.length();
            }
            if (index >= 0 && index < value.length()) {
                return new PyString(String.valueOf(value.charAt(index)));
            }
            throw new RuntimeException("string index out of range");
        }
        return super.getItem(key);
    }
    
    public PyString getSlice(PySlice slice) {
        int size = value.length();
        int start = slice.getStart() != null ? slice.getStart().intValue() : 0;
        int end = slice.getEnd() != null ? slice.getEnd().intValue() : size;
        int step = slice.getStep().intValue();
        
        if (start < 0) start += size;
        if (end < 0) end += size;
        start = Math.max(0, Math.min(start, size));
        end = Math.max(0, Math.min(end, size));
        
        if (step == 1) {
            return new PyString(value.substring(start, end));
        }
        
        StringBuilder result = new StringBuilder();
        if (step > 0) {
            for (int i = start; i < end; i += step) {
                result.append(value.charAt(i));
            }
        } else if (step < 0) {
            for (int i = start; i > end; i += step) {
                result.append(value.charAt(i));
            }
        }
        return new PyString(result.toString());
    }
    
    @Override
    public PyIterator getIterator() {
        return new PyIterator() {
            private int index = 0;
            
            @Override
            public boolean hasNext() {
                return index < value.length();
            }
            
            @Override
            public PyObject next() {
                return new PyString(String.valueOf(value.charAt(index++)));
            }
        };
    }
    
    @Override
    public PyObject getAttribute(String name) {
        if ("format".equals(name)) {
            return new PyBuiltinFunction("format", args -> {
                return format(args);
            });
        }
        return super.getAttribute(name);
    }
}
