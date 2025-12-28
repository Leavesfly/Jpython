package com.jpython.interpreter;

import com.jpython.lexer.Lexer;
import com.jpython.parser.SimpleParser;
import com.jpython.parser.ast.*;
import com.jpython.runtime.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ModuleLoader {
    private final Map<String, PyModule> loadedModules = new HashMap<>();
    private final SimpleInterpreter interpreter;
    private final List<String> searchPaths = new ArrayList<>();
    
    public ModuleLoader(SimpleInterpreter interpreter) {
        this.interpreter = interpreter;
        searchPaths.add(".");
        searchPaths.add("lib");
        searchPaths.add("modules");
        
        // 添加环境变量中的PYTHONPATH
        String pythonPath = System.getenv("PYTHONPATH");
        if (pythonPath != null) {
            for (String path : pythonPath.split(":")) {
                if (!path.isEmpty()) {
                    searchPaths.add(path);
                }
            }
        }
    }
    
    public PyModule loadModule(String moduleName) {
        if (loadedModules.containsKey(moduleName)) {
            return loadedModules.get(moduleName);
        }
        
        PyModule module = BuiltinModules.getBuiltinModule(moduleName);
        if (module != null) {
            loadedModules.put(moduleName, module);
            return module;
        }
        
        // 支持包的子模块（例如: mypackage.utils）
        if (moduleName.contains(".")) {
            String[] parts = moduleName.split("\\.", 2);
            String packageName = parts[0];
            String subModuleName = parts[1];
            
            // 先加载包
            loadModule(packageName);
            
            // 然后加载子模块
            for (String searchPath : searchPaths) {
                Path subModulePath = Paths.get(searchPath, packageName, subModuleName + ".py");
                if (Files.exists(subModulePath)) {
                    try {
                        module = loadModuleFromFile(moduleName, subModulePath);
                        loadedModules.put(moduleName, module);
                        return module;
                    } catch (IOException e) {
                        throw new RuntimeException("Failed to load submodule: " + moduleName, e);
                    }
                }
            }
        }
        
        // 尝试加载包（目录 + __init__.py）
        for (String searchPath : searchPaths) {
            Path packagePath = Paths.get(searchPath, moduleName, "__init__.py");
            if (Files.exists(packagePath)) {
                try {
                    module = loadModuleFromFile(moduleName, packagePath);
                    loadedModules.put(moduleName, module);
                    return module;
                } catch (IOException e) {
                    throw new RuntimeException("Failed to load package: " + moduleName, e);
                }
            }
        }
        
        // 尝试加载模块（.py文件）
        for (String searchPath : searchPaths) {
            Path modulePath = Paths.get(searchPath, moduleName + ".py");
            if (Files.exists(modulePath)) {
                try {
                    module = loadModuleFromFile(moduleName, modulePath);
                    loadedModules.put(moduleName, module);
                    return module;
                } catch (IOException e) {
                    throw new RuntimeException("Failed to load module: " + moduleName, e);
                }
            }
        }
        
        throw new RuntimeException("No module named '" + moduleName + "'");
    }
    
    private PyModule loadModuleFromFile(String moduleName, Path modulePath) throws IOException {
        String source = Files.readString(modulePath);
        
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        PyModule module = new PyModule(moduleName);
        module.setFile(modulePath.toAbsolutePath().toString());
        
        // 使用独立的解释器执行模块，以拥有自己的全局环境
        SimpleInterpreter moduleInterpreter = new SimpleInterpreter();
        Environment moduleEnv = moduleInterpreter.getCurrentEnv();
        
        // 设置模块特殊变量
        moduleEnv.define("__name__", new PyString(moduleName));
        moduleEnv.define("__file__", new PyString(modulePath.toAbsolutePath().toString()));
        
        // 执行模块代码
        moduleInterpreter.visitProgram(program);
        
        // 收集模块导出
        for (Map.Entry<String, PyObject> entry : moduleEnv.getAllVariables().entrySet()) {
            module.define(entry.getKey(), entry.getValue());
        }
        
        return module;
    }
    
    public void addSearchPath(String path) {
        searchPaths.add(path);
    }
}
