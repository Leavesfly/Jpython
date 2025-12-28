package com.jpython.runtime;

/**
 * Python切片对象
 */
public class PySlice extends PyObject {
    private final Long start;
    private final Long end;
    private final Long step;
    
    public PySlice(Long start, Long end, Long step) {
        this.start = start;
        this.end = end;
        this.step = step != null ? step : 1L;
    }
    
    public Long getStart() {
        return start;
    }
    
    public Long getEnd() {
        return end;
    }
    
    public Long getStep() {
        return step;
    }
    
    @Override
    public String getTypeName() {
        return "slice";
    }
    
    @Override
    public boolean toBoolean() {
        return true;
    }
    
    @Override
    public String toStr() {
        return "slice(" + start + ", " + end + ", " + step + ")";
    }
}
