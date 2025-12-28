package com.jpython.interpreter;

import com.jpython.parser.ast.*;
import com.jpython.runtime.*;
import com.jpython.exception.JPythonException;
import com.jpython.exception.PythonException;
import java.util.*;

/**
 * 简化的Python解释器 - 核心执行引擎
 * 使用访问者模式遍历AST并执行
 */
public class SimpleInterpreter implements ASTVisitor<PyObject> {
    private Environment globalEnv;
    private Environment currentEnv;
    private ModuleLoader moduleLoader;
    
    // 控制流标志
    private boolean shouldReturn = false;
    private PyObject returnValue = null;
    private boolean shouldBreak = false;
    private boolean shouldContinue = false;
    
    public SimpleInterpreter() {
        this.globalEnv = new Environment();
        this.currentEnv = globalEnv;
        this.moduleLoader = new ModuleLoader(this);
        setupBuiltins();
    }
    
    public Environment getCurrentEnv() {
        return currentEnv;
    }
    
    public void setCurrentEnv(Environment env) {
        this.currentEnv = env;
    }
    
    /**
     * 设置内置函数
     */
    private void setupBuiltins() {
        // print函数
        globalEnv.define("print", new PyBuiltinFunction("print", args -> {
            for (int i = 0; i < args.length; i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(args[i].toStr());
            }
            System.out.println();
            return PyNone.INSTANCE;
        }));
        
        // len函数
        globalEnv.define("len", new PyBuiltinFunction("len", args -> {
            if (args.length != 1) {
                throw new RuntimeException("len() takes exactly one argument");
            }
            return new PyInteger(args[0].length());
        }));
        
        // range函数
        globalEnv.define("range", new PyBuiltinFunction("range", args -> {
            long start = 0, stop, step = 1;
            if (args.length == 1) {
                stop = ((PyInteger) args[0]).getValue();
            } else if (args.length == 2) {
                start = ((PyInteger) args[0]).getValue();
                stop = ((PyInteger) args[1]).getValue();
            } else if (args.length == 3) {
                start = ((PyInteger) args[0]).getValue();
                stop = ((PyInteger) args[1]).getValue();
                step = ((PyInteger) args[2]).getValue();
            } else {
                throw new RuntimeException("range() takes 1 to 3 arguments");
            }
            
            List<PyObject> result = new ArrayList<>();
            if (step > 0) {
                for (long i = start; i < stop; i += step) {
                    result.add(new PyInteger(i));
                }
            } else {
                for (long i = start; i > stop; i += step) {
                    result.add(new PyInteger(i));
                }
            }
            return new PyList(result);
        }));
        
        // type函数
        globalEnv.define("type", new PyBuiltinFunction("type", args -> {
            if (args.length != 1) {
                throw new RuntimeException("type() takes exactly one argument");
            }
            return new PyString("<class '" + args[0].getTypeName() + "'>");
        }));
        
        // str函数
        globalEnv.define("str", new PyBuiltinFunction("str", args -> {
            if (args.length != 1) {
                throw new RuntimeException("str() takes exactly one argument");
            }
            return new PyString(args[0].toStr());
        }));
        
        // int函数
        globalEnv.define("int", new PyBuiltinFunction("int", args -> {
            if (args.length != 1) {
                throw new RuntimeException("int() takes exactly one argument");
            }
            if (args[0] instanceof PyInteger) {
                return args[0];
            }
            if (args[0] instanceof PyFloat) {
                return new PyInteger((long) ((PyFloat) args[0]).getValue());
            }
            if (args[0] instanceof PyString) {
                return new PyInteger(Long.parseLong(((PyString) args[0]).getValue()));
            }
            throw new RuntimeException("int() argument must be a string or a number");
        }));
        
        // float函数
        globalEnv.define("float", new PyBuiltinFunction("float", args -> {
            if (args.length != 1) {
                throw new RuntimeException("float() takes exactly one argument");
            }
            if (args[0] instanceof PyFloat) {
                return args[0];
            }
            if (args[0] instanceof PyInteger) {
                return new PyFloat(((PyInteger) args[0]).getValue());
            }
            if (args[0] instanceof PyString) {
                return new PyFloat(Double.parseDouble(((PyString) args[0]).getValue()));
            }
            throw new RuntimeException("float() argument must be a string or a number");
        }));
    }
    
    /**
     * 执行程序
     */
    public void execute(Program program) {
        visitProgram(program);
    }
    
    @Override
    public PyObject visitProgram(Program node) {
        for (Statement stmt : node.getStatements()) {
            stmt.accept(this);
            if (shouldReturn || shouldBreak || shouldContinue) {
                break;
            }
        }
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitExpressionStatement(ExpressionStatement node) {
        return node.getExpression().accept(this);
    }
    
    @Override
    public PyObject visitAssignment(Assignment node) {
        PyObject value = node.getValue().accept(this);
        currentEnv.set(node.getTarget(), value);
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitMultipleAssignment(MultipleAssignment node) {
        PyObject value = node.getValue().accept(this);
        
        // 值必须是可迭代的
        PyIterator iterator = value.getIterator();
        List<String> targets = node.getTargets();
        
        for (String target : targets) {
            if (!iterator.hasNext()) {
                throw new PythonException(PyException.valueError(
                    "not enough values to unpack (expected " + targets.size() + ")"
                ));
            }
            currentEnv.set(target, iterator.next());
        }
        
        if (iterator.hasNext()) {
            throw new PythonException(PyException.valueError(
                "too many values to unpack (expected " + targets.size() + ")"
            ));
        }
        
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitIfStatement(IfStatement node) {
        PyObject condition = node.getCondition().accept(this);
        
        if (condition.toBoolean()) {
            executeBlock(node.getThenBranch());
        } else {
            boolean executed = false;
            for (IfStatement.ElifClause elifClause : node.getElifClauses()) {
                PyObject elifCond = elifClause.getCondition().accept(this);
                if (elifCond.toBoolean()) {
                    executeBlock(elifClause.getBody());
                    executed = true;
                    break;
                }
            }
            
            if (!executed && node.getElseBranch() != null) {
                executeBlock(node.getElseBranch());
            }
        }
        
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitWhileStatement(WhileStatement node) {
        while (true) {
            PyObject condition = node.getCondition().accept(this);
            if (!condition.toBoolean()) {
                break;
            }
            
            executeBlock(node.getBody());
            
            if (shouldBreak) {
                shouldBreak = false;
                break;
            }
            if (shouldContinue) {
                shouldContinue = false;
                continue;
            }
            if (shouldReturn) {
                break;
            }
        }
        
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitForStatement(ForStatement node) {
        PyObject iterable = node.getIterable().accept(this);
        PyIterator iterator = iterable.getIterator();
        
        while (iterator.hasNext()) {
            PyObject item = iterator.next();
            currentEnv.set(node.getVariable(), item);
            
            executeBlock(node.getBody());
            
            if (shouldBreak) {
                shouldBreak = false;
                break;
            }
            if (shouldContinue) {
                shouldContinue = false;
                continue;
            }
            if (shouldReturn) {
                break;
            }
        }
        
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitFunctionDef(FunctionDef node) {
        PyFunction function = new PyFunction(
            node.getName(),
            node.getParameters(),
            node.getBody(),
            currentEnv
        );
        currentEnv.define(node.getName(), function);
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitClassDef(ClassDef node) {
        PyClass superclass = null;
        if (node.getSuperclass() != null) {
            PyObject superObj = currentEnv.get(node.getSuperclass());
            if (superObj instanceof PyClass) {
                superclass = (PyClass) superObj;
            }
        }
        
        PyClass pyClass = new PyClass(node.getName(), superclass);
        
        Environment classEnv = new Environment(currentEnv);
        Environment previousEnv = currentEnv;
        currentEnv = classEnv;
        
        try {
            for (Statement stmt : node.getBody()) {
                if (stmt instanceof FunctionDef) {
                    FunctionDef funcDef = (FunctionDef) stmt;
                    PyFunction method = new PyFunction(
                        funcDef.getName(),
                        funcDef.getParameters(),
                        funcDef.getBody(),
                        classEnv
                    );
                    pyClass.addMethod(funcDef.getName(), method);
                } else if (stmt instanceof Assignment) {
                    Assignment assign = (Assignment) stmt;
                    PyObject value = assign.getValue().accept(this);
                    pyClass.addAttribute(assign.getTarget(), value);
                }
            }
        } finally {
            currentEnv = previousEnv;
        }
        
        currentEnv.define(node.getName(), pyClass);
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitReturnStatement(ReturnStatement node) {
        if (node.getValue() != null) {
            returnValue = node.getValue().accept(this);
        } else {
            returnValue = PyNone.INSTANCE;
        }
        shouldReturn = true;
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitPassStatement(PassStatement node) {
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitBreakStatement(BreakStatement node) {
        shouldBreak = true;
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitContinueStatement(ContinueStatement node) {
        shouldContinue = true;
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitImportStatement(ImportStatement node) {
        PyModule module = moduleLoader.loadModule(node.getModuleName());
        
        // 处理子模块导入（例如: import mypackage.utils）
        if (node.getModuleName().contains(".")) {
            String[] parts = node.getModuleName().split("\\.");
            String topLevelName = parts[0];
            
            // 获取顶层模块/包
            PyModule topLevelModule = moduleLoader.loadModule(topLevelName);
            
            // 将子模块附加到父模块
            PyModule currentModule = topLevelModule;
            for (int i = 1; i < parts.length; i++) {
                String subModuleName = String.join(".", java.util.Arrays.copyOfRange(parts, 0, i + 1));
                PyModule subModule = moduleLoader.loadModule(subModuleName);
                currentModule.setAttribute(parts[i], subModule);
                currentModule = subModule;
            }
            
            // 导入顶层模块
            String name = node.getAlias() != null ? node.getAlias() : topLevelName;
            currentEnv.define(name, topLevelModule);
        } else {
            // 普通模块导入
            String name = node.getAlias() != null ? node.getAlias() : node.getModuleName();
            currentEnv.define(name, module);
        }
        
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitFromImportStatement(FromImportStatement node) {
        PyModule module = moduleLoader.loadModule(node.getModuleName());
        
        for (FromImportStatement.ImportItem item : node.getItems()) {
            String importName = item.getName();
            String localName = item.getAlias() != null ? item.getAlias() : importName;
            
            PyObject value = module.get(importName);
            currentEnv.define(localName, value);
        }
        
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitTryStatement(TryStatement node) {
        PyException caughtException = null;
        
        try {
            executeBlock(node.getTryBlock());
        } catch (PythonException e) {
            caughtException = e.getPyException();
            
            boolean handled = false;
            for (TryStatement.ExceptClause clause : node.getExceptClauses()) {
                if (clause.getExceptionType() == null || 
                    e.matches(clause.getExceptionType())) {
                    
                    if (clause.getVariable() != null) {
                        currentEnv.define(clause.getVariable(), caughtException);
                    }
                    
                    executeBlock(clause.getBody());
                    handled = true;
                    break;
                }
            }
            
            if (!handled) {
                if (node.getFinallyBlock() != null) {
                    executeBlock(node.getFinallyBlock());
                }
                throw e;
            }
        } finally {
            if (node.getFinallyBlock() != null) {
                executeBlock(node.getFinallyBlock());
            }
        }
        
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitRaiseStatement(RaiseStatement node) {
        if (node.getException() == null) {
            throw new PythonException(PyException.runtimeError("No active exception to re-raise"));
        }
        
        PyObject exceptionObj = node.getException().accept(this);
        
        if (exceptionObj instanceof PyString) {
            throw new PythonException(PyException.runtimeError(((PyString) exceptionObj).getValue()));
        } else if (exceptionObj instanceof PyException) {
            throw new PythonException((PyException) exceptionObj);
        } else {
            throw new PythonException(PyException.runtimeError(exceptionObj.toStr()));
        }
    }
    
    // Expression visitors
    
    @Override
    public PyObject visitIntegerLiteral(IntegerLiteral node) {
        return new PyInteger(node.getValue());
    }
    
    @Override
    public PyObject visitFloatLiteral(FloatLiteral node) {
        return new PyFloat(node.getValue());
    }
    
    @Override
    public PyObject visitStringLiteral(StringLiteral node) {
        return new PyString(node.getValue());
    }
    
    @Override
    public PyObject visitBooleanLiteral(BooleanLiteral node) {
        return PyBool.of(node.getValue());
    }
    
    @Override
    public PyObject visitNoneLiteral(NoneLiteral node) {
        return PyNone.INSTANCE;
    }
    
    @Override
    public PyObject visitIdentifier(Identifier node) {
        return currentEnv.get(node.getName());
    }
    
    @Override
    public PyObject visitBinaryOp(BinaryOp node) {
        PyObject left = node.getLeft().accept(this);
        
        // 短路求值
        if (node.getOperator() == BinaryOp.Operator.AND) {
            if (!left.toBoolean()) {
                return PyBool.FALSE;
            }
            PyObject right = node.getRight().accept(this);
            return PyBool.of(right.toBoolean());
        }
        
        if (node.getOperator() == BinaryOp.Operator.OR) {
            if (left.toBoolean()) {
                return PyBool.TRUE;
            }
            PyObject right = node.getRight().accept(this);
            return PyBool.of(right.toBoolean());
        }
        
        PyObject right = node.getRight().accept(this);
        
        switch (node.getOperator()) {
            case ADD: return left.add(right);
            case SUB: return left.sub(right);
            case MUL: return left.mul(right);
            case DIV: return left.div(right);
            case FLOOR_DIV: return left.floorDiv(right);
            case MOD: return left.mod(right);
            case POW: return left.pow(right);
            
            case EQ: return PyBool.of(left.eq(right));
            case NE: return PyBool.of(left.ne(right));
            case LT: return PyBool.of(left.lt(right));
            case GT: return PyBool.of(left.gt(right));
            case LE: return PyBool.of(left.le(right));
            case GE: return PyBool.of(left.ge(right));
            
            case IN:
                if (right instanceof PyList) {
                    for (PyObject elem : ((PyList) right).getElements()) {
                        if (left.eq(elem)) {
                            return PyBool.TRUE;
                        }
                    }
                    return PyBool.FALSE;
                }
                throw new RuntimeException("'in' requires iterable");
                
            case IS:
                return PyBool.of(left == right);
                
            default:
                throw new RuntimeException("Unknown operator: " + node.getOperator());
        }
    }
    
    @Override
    public PyObject visitUnaryOp(UnaryOp node) {
        PyObject operand = node.getOperand().accept(this);
        
        switch (node.getOperator()) {
            case PLUS:
                return operand.pos();
            case MINUS:
                return operand.neg();
            case NOT:
                return PyBool.of(!operand.toBoolean());
            default:
                throw new RuntimeException("Unknown unary operator: " + node.getOperator());
        }
    }
    
    @Override
    public PyObject visitListLiteral(ListLiteral node) {
        List<PyObject> elements = new ArrayList<>();
        for (Expression expr : node.getElements()) {
            elements.add(expr.accept(this));
        }
        return new PyList(elements);
    }
    
    @Override
    public PyObject visitDictLiteral(DictLiteral node) {
        Map<String, PyObject> map = new HashMap<>();
        for (DictLiteral.DictEntry entry : node.getEntries()) {
            String key = entry.getKey().accept(this).toStr();
            PyObject value = entry.getValue().accept(this);
            map.put(key, value);
        }
        return new PyDict(map);
    }
    
    @Override
    public PyObject visitTupleLiteral(TupleLiteral node) {
        List<PyObject> elements = new ArrayList<>();
        for (Expression expr : node.getElements()) {
            elements.add(expr.accept(this));
        }
        return new PyTuple(elements);
    }
    
    @Override
    public PyObject visitFunctionCall(FunctionCall node) {
        PyObject function = node.getFunction().accept(this);
        
        List<PyObject> args = new ArrayList<>();
        for (Expression arg : node.getArguments()) {
            args.add(arg.accept(this));
        }
        
        // 调用内置函数
        if (function.isCallable()) {
            if (function instanceof PyBuiltinFunction) {
                return function.call(args.toArray(new PyObject[0]));
            }
            
            if (function instanceof PyFunction) {
                return callUserFunction((PyFunction) function, args);
            }
            
            // 支持PyBoundMethod
            if (function instanceof PyBoundMethod) {
                PyBoundMethod boundMethod = (PyBoundMethod) function;
                List<PyObject> allArgs = new ArrayList<>();
                allArgs.add(boundMethod.getInstance());
                allArgs.addAll(args);
                return callUserFunction(boundMethod.getFunction(), allArgs);
            }
            
            // 支持PyClass实例化
            if (function instanceof PyClass) {
                PyClass pyClass = (PyClass) function;
                PyInstance instance = new PyInstance(pyClass);
                
                // 调用__init__方法
                try {
                    PyObject initMethod = pyClass.getAttribute("__init__");
                    if (initMethod instanceof PyFunction) {
                        List<PyObject> initArgs = new ArrayList<>();
                        initArgs.add(instance);
                        initArgs.addAll(args);
                        callUserFunction((PyFunction) initMethod, initArgs);
                    }
                } catch (RuntimeException e) {
                    // __init__不存在，忽略
                }
                
                return instance;
            }
            
            // 支持其他可调用对象
            return function.call(args.toArray(new PyObject[0]));
        }
        
        throw new RuntimeException("Object is not callable");
    }
    
    private PyObject callUserFunction(PyFunction function, List<PyObject> args) {
        // 创建新的环境
        Environment funcEnv = new Environment(function.getClosure());
        
        // 绑定参数
        List<String> params = function.getParameters();
        if (args.size() != params.size()) {
            throw new RuntimeException(function.getName() + "() takes " + params.size() + 
                " arguments but " + args.size() + " were given");
        }
        
        for (int i = 0; i < params.size(); i++) {
            funcEnv.define(params.get(i), args.get(i));
        }
        
        // 执行函数体
        Environment previousEnv = currentEnv;
        currentEnv = funcEnv;
        
        try {
            for (Statement stmt : function.getBody()) {
                stmt.accept(this);
                if (shouldReturn) {
                    shouldReturn = false;
                    PyObject result = returnValue;
                    returnValue = null;
                    return result;
                }
            }
            return PyNone.INSTANCE;
        } finally {
            currentEnv = previousEnv;
        }
    }
    
    @Override
    public PyObject visitIndexAccess(IndexAccess node) {
        PyObject object = node.getObject().accept(this);
        PyObject index = node.getIndex().accept(this);
        
        // 如果index是切片表达式,特殊处理
        if (index instanceof PySlice) {
            PySlice slice = (PySlice) index;
            if (object instanceof PyList) {
                return ((PyList) object).getSlice(slice);
            } else if (object instanceof PyString) {
                return ((PyString) object).getSlice(slice);
            }
            throw new PythonException(PyException.typeError("Slicing not supported for " + object.getTypeName()));
        }
        
        return object.getItem(index);
    }
    
    @Override
    public PyObject visitAttributeAccess(AttributeAccess node) {
        PyObject object = node.getObject().accept(this);
        return object.getAttribute(node.getAttribute());
    }
    
    @Override
    public PyObject visitSlice(SliceExpr node) {
        Long start = null;
        Long end = null;
        Long step = null;
        
        if (node.getStart() != null) {
            PyObject startObj = node.getStart().accept(this);
            if (startObj instanceof PyInteger) {
                start = ((PyInteger) startObj).getValue();
            }
        }
        
        if (node.getEnd() != null) {
            PyObject endObj = node.getEnd().accept(this);
            if (endObj instanceof PyInteger) {
                end = ((PyInteger) endObj).getValue();
            }
        }
        
        if (node.getStep() != null) {
            PyObject stepObj = node.getStep().accept(this);
            if (stepObj instanceof PyInteger) {
                step = ((PyInteger) stepObj).getValue();
            }
        }
        
        return new PySlice(start, end, step);
    }
    
    @Override
    public PyObject visitLambda(LambdaExpr node) {
        return new PyFunction(
            "<lambda>",
            node.getParameters(),
            Collections.singletonList(new ReturnStatement(node.getBody())),
            currentEnv
        );
    }
    
    @Override
    public PyObject visitListComprehension(ListComprehension node) {
        PyObject iterable = node.getIterable().accept(this);
        PyIterator iterator = iterable.getIterator();
        
        List<PyObject> result = new ArrayList<>();
        while (iterator.hasNext()) {
            PyObject item = iterator.next();
            currentEnv.set(node.getVariable(), item);
            
            if (node.getCondition() != null) {
                PyObject condResult = node.getCondition().accept(this);
                if (!condResult.toBoolean()) {
                    continue;
                }
            }
            
            PyObject element = node.getElement().accept(this);
            result.add(element);
        }
        
        return new PyList(result);
    }
    
    private void executeBlock(List<Statement> statements) {
        for (Statement stmt : statements) {
            stmt.accept(this);
            if (shouldReturn || shouldBreak || shouldContinue) {
                break;
            }
        }
    }
}
