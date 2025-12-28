package com.jpython;

import com.jpython.interpreter.ModuleLoader;
import com.jpython.interpreter.SimpleInterpreter;
import com.jpython.runtime.PyModule;
import com.jpython.runtime.PyObject;
import com.jpython.runtime.PyFloat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 模块系统单元测试
 */
public class ModuleSystemTest {

    private SimpleInterpreter interpreter;
    private ModuleLoader moduleLoader;

    @BeforeEach
    public void setUp() {
        interpreter = new SimpleInterpreter();
        moduleLoader = new ModuleLoader(interpreter);
    }

    @Test
    public void testLoadBuiltinModule() {
        PyModule mathModule = moduleLoader.loadModule("math");
        assertNotNull(mathModule);
        assertEquals("math", mathModule.getName());
    }

    @Test
    public void testMathModuleConstants() {
        PyModule mathModule = moduleLoader.loadModule("math");
        
        PyObject pi = mathModule.get("pi");
        assertNotNull(pi);
        assertTrue(pi instanceof PyFloat);
        assertEquals(Math.PI, ((PyFloat) pi).getValue(), 0.0001);
        
        PyObject e = mathModule.get("e");
        assertNotNull(e);
        assertTrue(e instanceof PyFloat);
        assertEquals(Math.E, ((PyFloat) e).getValue(), 0.0001);
    }

    @Test
    public void testMathModuleFunctions() {
        PyModule mathModule = moduleLoader.loadModule("math");
        
        assertTrue(mathModule.has("sqrt"));
        assertTrue(mathModule.has("sin"));
        assertTrue(mathModule.has("cos"));
        assertTrue(mathModule.has("pow"));
    }

    @Test
    public void testSysModule() {
        PyModule sysModule = moduleLoader.loadModule("sys");
        assertNotNull(sysModule);
        
        assertTrue(sysModule.has("version"));
        assertTrue(sysModule.has("platform"));
    }

    @Test
    public void testRandomModule() {
        PyModule randomModule = moduleLoader.loadModule("random");
        assertNotNull(randomModule);
        
        assertTrue(randomModule.has("random"));
        assertTrue(randomModule.has("randint"));
        assertTrue(randomModule.has("choice"));
    }

    @Test
    public void testModuleCaching() {
        PyModule math1 = moduleLoader.loadModule("math");
        PyModule math2 = moduleLoader.loadModule("math");
        
        assertSame(math1, math2, "Same module should be cached");
    }

    @Test
    public void testModuleNotFound() {
        assertThrows(RuntimeException.class, () -> {
            moduleLoader.loadModule("nonexistent_module");
        });
    }

    @Test
    public void testModuleHasAttribute() {
        PyModule mathModule = moduleLoader.loadModule("math");
        assertTrue(mathModule.has("pi"));
        assertFalse(mathModule.has("nonexistent"));
    }

    @Test
    public void testSearchPaths() {
        moduleLoader.addSearchPath("custom_modules");
        // 验证搜索路径已添加（通过加载自定义模块测试）
        // 注意：此测试需要实际的自定义模块文件才能完全验证
    }
}
