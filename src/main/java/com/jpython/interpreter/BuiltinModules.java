package com.jpython.interpreter;

import com.jpython.runtime.*;
import java.io.*;
import java.util.*;

public class BuiltinModules {
    
    public static PyModule getBuiltinModule(String name) {
        switch (name) {
            case "math":
                return createMathModule();
            case "sys":
                return createSysModule();
            case "random":
                return createRandomModule();
            case "os":
                return createOsModule();
            case "json":
                return createJsonModule();
            case "time":
                return createTimeModule();
            default:
                return null;
        }
    }
    
    private static PyModule createMathModule() {
        PyModule math = new PyModule("math");
        
        math.define("pi", new PyFloat(Math.PI));
        math.define("e", new PyFloat(Math.E));
        
        math.define("sqrt", new PyBuiltinFunction("sqrt", args -> {
            if (args.length != 1) throw new RuntimeException("sqrt() takes 1 argument");
            double val = ((PyFloat) args[0]).getValue();
            return new PyFloat(Math.sqrt(val));
        }));
        
        math.define("sin", new PyBuiltinFunction("sin", args -> {
            if (args.length != 1) throw new RuntimeException("sin() takes 1 argument");
            double val = toDouble(args[0]);
            return new PyFloat(Math.sin(val));
        }));
        
        math.define("cos", new PyBuiltinFunction("cos", args -> {
            if (args.length != 1) throw new RuntimeException("cos() takes 1 argument");
            double val = toDouble(args[0]);
            return new PyFloat(Math.cos(val));
        }));
        
        math.define("tan", new PyBuiltinFunction("tan", args -> {
            if (args.length != 1) throw new RuntimeException("tan() takes 1 argument");
            double val = toDouble(args[0]);
            return new PyFloat(Math.tan(val));
        }));
        
        math.define("floor", new PyBuiltinFunction("floor", args -> {
            if (args.length != 1) throw new RuntimeException("floor() takes 1 argument");
            double val = toDouble(args[0]);
            return new PyInteger((long) Math.floor(val));
        }));
        
        math.define("ceil", new PyBuiltinFunction("ceil", args -> {
            if (args.length != 1) throw new RuntimeException("ceil() takes 1 argument");
            double val = toDouble(args[0]);
            return new PyInteger((long) Math.ceil(val));
        }));
        
        math.define("pow", new PyBuiltinFunction("pow", args -> {
            if (args.length != 2) throw new RuntimeException("pow() takes 2 arguments");
            double base = toDouble(args[0]);
            double exp = toDouble(args[1]);
            return new PyFloat(Math.pow(base, exp));
        }));
        
        return math;
    }
    
    private static PyModule createSysModule() {
        PyModule sys = new PyModule("sys");
        
        sys.define("version", new PyString("JPython 1.0.0 (Java)"));
        sys.define("platform", new PyString(System.getProperty("os.name")));
        
        PyList argv = new PyList();
        sys.define("argv", argv);
        
        return sys;
    }
    
    private static PyModule createRandomModule() {
        PyModule random = new PyModule("random");
        java.util.Random rand = new java.util.Random();
        
        random.define("random", new PyBuiltinFunction("random", args -> {
            if (args.length != 0) throw new RuntimeException("random() takes no arguments");
            return new PyFloat(rand.nextDouble());
        }));
        
        random.define("randint", new PyBuiltinFunction("randint", args -> {
            if (args.length != 2) throw new RuntimeException("randint() takes 2 arguments");
            long a = toLong(args[0]);
            long b = toLong(args[1]);
            return new PyInteger(a + (long)(rand.nextDouble() * (b - a + 1)));
        }));
        
        random.define("choice", new PyBuiltinFunction("choice", args -> {
            if (args.length != 1) throw new RuntimeException("choice() takes 1 argument");
            if (!(args[0] instanceof PyList)) {
                throw new RuntimeException("choice() requires a list");
            }
            PyList list = (PyList) args[0];
            if (list.length() == 0) {
                throw new RuntimeException("choice() from empty sequence");
            }
            int index = rand.nextInt(list.length());
            return list.getItem(new PyInteger(index));
        }));
        
        return random;
    }
    
    private static PyModule createOsModule() {
        PyModule os = new PyModule("os");
        
        os.define("getcwd", new PyBuiltinFunction("getcwd", args -> {
            if (args.length != 0) throw new RuntimeException("getcwd() takes no arguments");
            return new PyString(System.getProperty("user.dir"));
        }));
        
        os.define("listdir", new PyBuiltinFunction("listdir", args -> {
            if (args.length != 1) throw new RuntimeException("listdir() takes 1 argument");
            String path = ((PyString) args[0]).getValue();
            File dir = new File(path);
            if (!dir.exists() || !dir.isDirectory()) {
                throw new RuntimeException("Not a directory: " + path);
            }
            String[] files = dir.list();
            List<PyObject> result = new ArrayList<>();
            if (files != null) {
                for (String f : files) {
                    result.add(new PyString(f));
                }
            }
            return new PyList(result);
        }));
        
        os.define("mkdir", new PyBuiltinFunction("mkdir", args -> {
            if (args.length != 1) throw new RuntimeException("mkdir() takes 1 argument");
            String path = ((PyString) args[0]).getValue();
            File dir = new File(path);
            if (!dir.mkdir()) {
                throw new RuntimeException("Failed to create directory: " + path);
            }
            return PyNone.INSTANCE;
        }));
        
        os.define("remove", new PyBuiltinFunction("remove", args -> {
            if (args.length != 1) throw new RuntimeException("remove() takes 1 argument");
            String path = ((PyString) args[0]).getValue();
            File file = new File(path);
            if (!file.delete()) {
                throw new RuntimeException("Failed to remove file: " + path);
            }
            return PyNone.INSTANCE;
        }));
        
        PyModule path = new PyModule("path");
        path.define("exists", new PyBuiltinFunction("exists", args -> {
            if (args.length != 1) throw new RuntimeException("exists() takes 1 argument");
            String pathStr = ((PyString) args[0]).getValue();
            return PyBool.of(new File(pathStr).exists());
        }));
        
        path.define("isfile", new PyBuiltinFunction("isfile", args -> {
            if (args.length != 1) throw new RuntimeException("isfile() takes 1 argument");
            String pathStr = ((PyString) args[0]).getValue();
            File f = new File(pathStr);
            return PyBool.of(f.exists() && f.isFile());
        }));
        
        path.define("isdir", new PyBuiltinFunction("isdir", args -> {
            if (args.length != 1) throw new RuntimeException("isdir() takes 1 argument");
            String pathStr = ((PyString) args[0]).getValue();
            File f = new File(pathStr);
            return PyBool.of(f.exists() && f.isDirectory());
        }));
        
        path.define("join", new PyBuiltinFunction("join", args -> {
            if (args.length < 1) throw new RuntimeException("join() takes at least 1 argument");
            StringBuilder result = new StringBuilder(((PyString) args[0]).getValue());
            for (int i = 1; i < args.length; i++) {
                result.append(File.separator).append(((PyString) args[i]).getValue());
            }
            return new PyString(result.toString());
        }));
        
        os.define("path", path);
        return os;
    }
    
    private static PyModule createJsonModule() {
        PyModule json = new PyModule("json");
        
        json.define("dumps", new PyBuiltinFunction("dumps", args -> {
            if (args.length != 1) throw new RuntimeException("dumps() takes 1 argument");
            return new PyString(toJsonString(args[0]));
        }));
        
        json.define("loads", new PyBuiltinFunction("loads", args -> {
            if (args.length != 1) throw new RuntimeException("loads() takes 1 argument");
            String jsonStr = ((PyString) args[0]).getValue();
            return parseJsonString(jsonStr);
        }));
        
        return json;
    }
    
    private static PyModule createTimeModule() {
        PyModule time = new PyModule("time");
        
        time.define("time", new PyBuiltinFunction("time", args -> {
            if (args.length != 0) throw new RuntimeException("time() takes no arguments");
            return new PyFloat(System.currentTimeMillis() / 1000.0);
        }));
        
        time.define("sleep", new PyBuiltinFunction("sleep", args -> {
            if (args.length != 1) throw new RuntimeException("sleep() takes 1 argument");
            double seconds = toDouble(args[0]);
            try {
                Thread.sleep((long)(seconds * 1000));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return PyNone.INSTANCE;
        }));
        
        return time;
    }
    
    private static String toJsonString(PyObject obj) {
        if (obj instanceof PyString) {
            String val = ((PyString) obj).getValue();
            return "\"" + val.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
        } else if (obj instanceof PyInteger) {
            return String.valueOf(((PyInteger) obj).getValue());
        } else if (obj instanceof PyFloat) {
            return String.valueOf(((PyFloat) obj).getValue());
        } else if (obj instanceof PyBool) {
            return ((PyBool) obj).getValue() ? "true" : "false";
        } else if (obj instanceof PyNone) {
            return "null";
        } else if (obj instanceof PyList) {
            PyList list = (PyList) obj;
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.length(); i++) {
                if (i > 0) sb.append(",");
                sb.append(toJsonString(list.getItem(new PyInteger(i))));
            }
            sb.append("]");
            return sb.toString();
        } else if (obj instanceof PyDict) {
            PyDict dict = (PyDict) obj;
            StringBuilder sb = new StringBuilder("{");
            boolean first = true;
            for (Map.Entry<String, PyObject> entry : dict.getMap().entrySet()) {
                if (!first) sb.append(",");
                first = false;
                sb.append("\"").append(entry.getKey()).append("\"");
                sb.append(":");
                sb.append(toJsonString(entry.getValue()));
            }
            sb.append("}");
            return sb.toString();
        }
        throw new RuntimeException("Object of type " + obj.getTypeName() + " is not JSON serializable");
    }
    
    private static PyObject parseJsonString(String json) {
        json = json.trim();
        if (json.equals("null")) return PyNone.INSTANCE;
        if (json.equals("true")) return PyBool.TRUE;
        if (json.equals("false")) return PyBool.FALSE;
        if (json.startsWith("\"") && json.endsWith("\"")) {
            return new PyString(json.substring(1, json.length() - 1)
                .replace("\\\"", "\"")
                .replace("\\\\", "\\"));
        }
        if (json.startsWith("[")) {
            List<PyObject> items = new ArrayList<>();
            String content = json.substring(1, json.length() - 1).trim();
            if (!content.isEmpty()) {
                int depth = 0;
                int start = 0;
                for (int i = 0; i < content.length(); i++) {
                    char c = content.charAt(i);
                    if (c == '[' || c == '{') depth++;
                    else if (c == ']' || c == '}') depth--;
                    else if (c == ',' && depth == 0) {
                        items.add(parseJsonString(content.substring(start, i)));
                        start = i + 1;
                    }
                }
                items.add(parseJsonString(content.substring(start)));
            }
            return new PyList(items);
        }
        if (json.startsWith("{")) {
            PyDict dict = new PyDict();
            String content = json.substring(1, json.length() - 1).trim();
            if (!content.isEmpty()) {
                int depth = 0;
                int start = 0;
                for (int i = 0; i < content.length(); i++) {
                    char c = content.charAt(i);
                    if (c == '[' || c == '{') depth++;
                    else if (c == ']' || c == '}') depth--;
                    else if (c == ',' && depth == 0) {
                        parseJsonPair(dict, content.substring(start, i));
                        start = i + 1;
                    }
                }
                parseJsonPair(dict, content.substring(start));
            }
            return dict;
        }
        if (json.contains(".")) {
            return new PyFloat(Double.parseDouble(json));
        }
        return new PyInteger(Long.parseLong(json));
    }
    
    private static void parseJsonPair(PyDict dict, String pair) {
        int colonIndex = pair.indexOf(':');
        String keyStr = pair.substring(0, colonIndex).trim();
        String valStr = pair.substring(colonIndex + 1).trim();
        PyObject key = parseJsonString(keyStr);
        PyObject val = parseJsonString(valStr);
        dict.setItem(key, val);
    }
    
    private static double toDouble(PyObject obj) {
        if (obj instanceof PyFloat) {
            return ((PyFloat) obj).getValue();
        } else if (obj instanceof PyInteger) {
            return ((PyInteger) obj).getValue();
        }
        throw new RuntimeException("Expected number, got " + obj.getTypeName());
    }
    
    private static long toLong(PyObject obj) {
        if (obj instanceof PyInteger) {
            return ((PyInteger) obj).getValue();
        } else if (obj instanceof PyFloat) {
            return (long) ((PyFloat) obj).getValue();
        }
        throw new RuntimeException("Expected integer, got " + obj.getTypeName());
    }
}
