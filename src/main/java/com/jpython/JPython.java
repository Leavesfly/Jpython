package com.jpython;

import com.jpython.lexer.Lexer;
import com.jpython.lexer.Token;
import com.jpython.parser.SimpleParser;
import com.jpython.parser.ast.Program;
import com.jpython.interpreter.SimpleInterpreter;
import com.jpython.runtime.PyString;

import java.io.*;
import java.nio.file.*;
import java.util.List;

/**
 * JPython主入口类
 * 用法: java -jar jpython.jar script.py
 */
public class JPython {
    
    public static void main(String[] args) {
        if (args.length == 0) {
            // 启动REPL交互模式
            runREPL();
            return;
        }
        
        try {
            if (args[0].equals("-c")) {
                // 执行命令行代码
                if (args.length < 2) {
                    System.err.println("Expected code after -c");
                    System.exit(1);
                }
                runCode(args[1]);
            } else {
                // 执行文件
                runFile(args[0]);
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
    
    /**
     * 执行Python文件
     */
    private static void runFile(String filename) throws IOException {
        Path path = Paths.get(filename);
        if (!Files.exists(path)) {
            throw new FileNotFoundException("File not found: " + filename);
        }
        
        String source = Files.readString(path);
        runCode(source);
    }
    
    /**
     * 执行Python代码
     */
    private static void runCode(String source) {
        // 1. 词法分析
        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.tokenize();
        
        // 可选：打印tokens（调试用）
        if (System.getenv("DEBUG_TOKENS") != null) {
            System.out.println("=== Tokens ===");
            for (Token token : tokens) {
                System.out.println(token);
            }
            System.out.println();
        }
        
        // 2. 语法分析
        SimpleParser parser = new SimpleParser(tokens);
        Program program = parser.parse();
        
        // 可选：打印AST（调试用）
        if (System.getenv("DEBUG_AST") != null) {
            System.out.println("=== AST ===");
            System.out.println(program);
            System.out.println();
        }
        
        // 3. 执行
        SimpleInterpreter interpreter = new SimpleInterpreter();
        // 设置__name__为"__main__"
        interpreter.getCurrentEnv().define("__name__", new PyString("__main__"));
        interpreter.execute(program);
    }
    
    /**
     * REPL交互模式
     */
    private static void runREPL() {
        System.out.println("JPython " + getVersion() + " Interactive Shell");
        System.out.println("Type 'exit()' or 'quit()' to exit");
        System.out.println();
        
        SimpleInterpreter interpreter = new SimpleInterpreter();
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            StringBuilder multiLineBuffer = new StringBuilder();
            int indentLevel = 0;
            
            while (true) {
                String prompt = multiLineBuffer.length() == 0 ? ">>> " : "... ";
                System.out.print(prompt);
                System.out.flush();
                
                String line = reader.readLine();
                if (line == null) {
                    break;
                }
                
                // 退出命令
                if (multiLineBuffer.length() == 0 && 
                    (line.trim().equals("exit()") || line.trim().equals("quit()"))) {
                    break;
                }
                
                // 空行且有缓冲内容，执行
                if (line.trim().isEmpty() && multiLineBuffer.length() > 0) {
                    executeREPLCode(interpreter, multiLineBuffer.toString());
                    multiLineBuffer.setLength(0);
                    indentLevel = 0;
                    continue;
                }
                
                // 空行且无缓冲，忽略
                if (line.trim().isEmpty()) {
                    continue;
                }
                
                // 累积多行输入
                if (multiLineBuffer.length() > 0) {
                    multiLineBuffer.append("\n");
                }
                multiLineBuffer.append(line);
                
                // 检查是否需要继续输入
                String trimmed = line.trim();
                if (trimmed.endsWith(":") || trimmed.endsWith("\\")) {
                    indentLevel++;
                    continue;
                }
                
                // 单行语句直接执行
                if (indentLevel == 0) {
                    executeREPLCode(interpreter, multiLineBuffer.toString());
                    multiLineBuffer.setLength(0);
                }
            }
        } catch (IOException e) {
            System.err.println("IO Error: " + e.getMessage());
        }
        
        System.out.println("\nBye!");
    }
    
    private static void executeREPLCode(SimpleInterpreter interpreter, String code) {
        try {
            // 词法分析
            Lexer lexer = new Lexer(code);
            List<Token> tokens = lexer.tokenize();
            
            // 语法分析
            SimpleParser parser = new SimpleParser(tokens);
            Program program = parser.parse();
            
            // 执行
            interpreter.execute(program);
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            if (System.getenv("DEBUG") != null) {
                e.printStackTrace();
            }
        }
    }
    
    private static String getVersion() {
        return "1.0.0";
    }
}
