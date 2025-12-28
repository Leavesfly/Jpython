package com.jpython.parser;

import com.jpython.lexer.*;
import com.jpython.parser.ast.*;
import com.jpython.exception.JPythonException;
import java.util.*;

/**
 * 简化的Parser - 递归下降解析器
 * 支持基本的Python语法
 */
public class SimpleParser {
    private final List<Token> tokens;
    private int current = 0;
    
    public SimpleParser(List<Token> tokens) {
        this.tokens = tokens;
    }
    
    public Program parse() {
        List<Statement> statements = new ArrayList<>();
        
        while (!isAtEnd()) {
            if (match(TokenType.NEWLINE)) {
                continue;
            }
            statements.add(parseStatement());
        }
        
        return new Program(statements);
    }
    
    private Statement parseStatement() {
        // Import语句
        if (match(TokenType.IMPORT)) {
            return parseImport();
        }
        
        if (match(TokenType.FROM)) {
            return parseFromImport();
        }
        
        // 函数定义
        if (match(TokenType.DEF)) {
            return parseFunctionDef();
        }
        
        // 类定义
        if (match(TokenType.CLASS)) {
            return parseClassDef();
        }
        
        // Return语句
        if (match(TokenType.RETURN)) {
            return parseReturn();
        }
        
        // If语句
        if (match(TokenType.IF)) {
            return parseIf();
        }
        
        // While循环
        if (match(TokenType.WHILE)) {
            return parseWhile();
        }
        
        // For循环
        if (match(TokenType.FOR)) {
            return parseFor();
        }
        
        // Pass
        if (match(TokenType.PASS)) {
            consume(TokenType.NEWLINE, "Expected newline after 'pass'");
            return new PassStatement();
        }
        
        // Break
        if (match(TokenType.BREAK)) {
            consume(TokenType.NEWLINE, "Expected newline after 'break'");
            return new BreakStatement();
        }
        
        // Continue
        if (match(TokenType.CONTINUE)) {
            consume(TokenType.NEWLINE, "Expected newline after 'continue'");
            return new ContinueStatement();
        }
        
        // Try-except-finally
        if (match(TokenType.TRY)) {
            return parseTry();
        }
        
        // Raise
        if (match(TokenType.RAISE)) {
            return parseRaise();
        }
        
        // 赋值或表达式语句
        return parseAssignmentOrExpression();
    }
    
    private Statement parseImport() {
        // 支持点号分隔的模块名（例如: import mypackage.utils）
        StringBuilder moduleNameBuilder = new StringBuilder();
        moduleNameBuilder.append(consume(TokenType.IDENTIFIER, "Expected module name").getValue());
        
        while (match(TokenType.DOT)) {
            moduleNameBuilder.append(".");
            moduleNameBuilder.append(consume(TokenType.IDENTIFIER, "Expected module name after '.'").getValue());
        }
        
        String moduleName = moduleNameBuilder.toString();
        String alias = null;
        
        if (match(TokenType.AS)) {
            alias = consume(TokenType.IDENTIFIER, "Expected alias name").getValue();
        }
        
        consume(TokenType.NEWLINE, "Expected newline after import");
        return new ImportStatement(moduleName, alias);
    }
    
    private Statement parseFromImport() {
        Token moduleName = consume(TokenType.IDENTIFIER, "Expected module name");
        consume(TokenType.IMPORT, "Expected 'import'");
        
        List<FromImportStatement.ImportItem> items = new ArrayList<>();
        do {
            Token name = consume(TokenType.IDENTIFIER, "Expected import name");
            String alias = null;
            if (match(TokenType.AS)) {
                alias = consume(TokenType.IDENTIFIER, "Expected alias").getValue();
            }
            items.add(new FromImportStatement.ImportItem(name.getValue(), alias));
        } while (match(TokenType.COMMA));
        
        consume(TokenType.NEWLINE, "Expected newline after from-import");
        return new FromImportStatement(moduleName.getValue(), items);
    }
    
    private Statement parseFunctionDef() {
        Token name = consume(TokenType.IDENTIFIER, "Expected function name");
        consume(TokenType.LPAREN, "Expected '(' after function name");
        
        List<String> params = new ArrayList<>();
        if (!check(TokenType.RPAREN)) {
            do {
                params.add(consume(TokenType.IDENTIFIER, "Expected parameter name").getValue());
            } while (match(TokenType.COMMA));
        }
        
        consume(TokenType.RPAREN, "Expected ')' after parameters");
        consume(TokenType.COLON, "Expected ':' after function signature");
        consume(TokenType.NEWLINE, "Expected newline after ':'");
        
        List<Statement> body = parseBlock();
        
        return new FunctionDef(name.getValue(), params, body);
    }
    
    private Statement parseClassDef() {
        Token name = consume(TokenType.IDENTIFIER, "Expected class name");
        
        String superclass = null;
        if (match(TokenType.LPAREN)) {
            if (!check(TokenType.RPAREN)) {
                superclass = consume(TokenType.IDENTIFIER, "Expected superclass name").getValue();
            }
            consume(TokenType.RPAREN, "Expected ')' after superclass");
        }
        
        consume(TokenType.COLON, "Expected ':' after class header");
        consume(TokenType.NEWLINE, "Expected newline after ':'");
        
        List<Statement> body = parseBlock();
        
        return new ClassDef(name.getValue(), superclass, body);
    }
    
    private Statement parseReturn() {
        Expression value = null;
        
        if (!check(TokenType.NEWLINE) && !check(TokenType.DEDENT) && !isAtEnd()) {
            value = parseExpression();
        }
        
        if (!check(TokenType.DEDENT) && !isAtEnd()) {
            consume(TokenType.NEWLINE, "Expected newline after return");
        }
        return new ReturnStatement(value);
    }
    
    private Statement parseIf() {
        Expression condition = parseExpression();
        consume(TokenType.COLON, "Expected ':' after if condition");
        consume(TokenType.NEWLINE, "Expected newline after ':'");
        
        List<Statement> thenBranch = parseBlock();
        List<IfStatement.ElifClause> elifClauses = new ArrayList<>();
        List<Statement> elseBranch = null;
        
        // Elif子句
        while (match(TokenType.ELIF)) {
            Expression elifCond = parseExpression();
            consume(TokenType.COLON, "Expected ':' after elif condition");
            consume(TokenType.NEWLINE, "Expected newline after ':'");
            List<Statement> elifBody = parseBlock();
            elifClauses.add(new IfStatement.ElifClause(elifCond, elifBody));
        }
        
        // Else子句
        if (match(TokenType.ELSE)) {
            consume(TokenType.COLON, "Expected ':' after else");
            consume(TokenType.NEWLINE, "Expected newline after ':'");
            elseBranch = parseBlock();
        }
        
        return new IfStatement(condition, thenBranch, elifClauses, elseBranch);
    }
    
    private Statement parseWhile() {
        Expression condition = parseExpression();
        consume(TokenType.COLON, "Expected ':' after while condition");
        consume(TokenType.NEWLINE, "Expected newline after ':'");
        
        List<Statement> body = parseBlock();
        
        return new WhileStatement(condition, body);
    }
    
    private Statement parseFor() {
        Token var = consume(TokenType.IDENTIFIER, "Expected variable name");
        consume(TokenType.IN, "Expected 'in' after for variable");
        Expression iterable = parseExpression();
        consume(TokenType.COLON, "Expected ':' after for clause");
        consume(TokenType.NEWLINE, "Expected newline after ':'");
        
        List<Statement> body = parseBlock();
        
        return new ForStatement(var.getValue(), iterable, body);
    }
    
    private List<Statement> parseBlock() {
        consume(TokenType.INDENT, "Expected indentation");
        
        List<Statement> statements = new ArrayList<>();
        
        while (!check(TokenType.DEDENT) && !isAtEnd()) {
            if (match(TokenType.NEWLINE)) {
                continue;
            }
            statements.add(parseStatement());
        }
        
        consume(TokenType.DEDENT, "Expected dedent");
        
        return statements;
    }
    
    private Statement parseAssignmentOrExpression() {
        // 检查是否是多重赋值: a, b = 1, 2
        if (check(TokenType.IDENTIFIER)) {
            int savedPos = current;
            List<String> targets = new ArrayList<>();
            targets.add(consume(TokenType.IDENTIFIER, "Expected identifier").getValue());
            
            while (match(TokenType.COMMA)) {
                if (check(TokenType.IDENTIFIER)) {
                    targets.add(consume(TokenType.IDENTIFIER, "Expected identifier").getValue());
                } else {
                    // 不是多重赋值,回溯
                    current = savedPos;
                    break;
                }
            }
            
            if (targets.size() > 1 && match(TokenType.ASSIGN)) {
                // 多重赋值
                Expression value = parseExpression();
                consume(TokenType.NEWLINE, "Expected newline after assignment");
                return new MultipleAssignment(targets, value);
            } else if (targets.size() == 1 && match(TokenType.ASSIGN)) {
                // 普通赋值
                Expression value = parseExpression();
                consume(TokenType.NEWLINE, "Expected newline after assignment");
                return new Assignment(targets.get(0), value);
            } else {
                // 回溯,不是赋值语句
                current = savedPos;
            }
        }
        
        // 否则是表达式语句
        Expression expr = parseExpression();
        if (!isAtEnd()) {
            consume(TokenType.NEWLINE, "Expected newline after expression");
        }
        return new ExpressionStatement(expr);
    }
    
    private Expression parseExpression() {
        return parseOr();
    }
    
    private Expression parseOr() {
        Expression left = parseAnd();
        
        while (match(TokenType.OR)) {
            Expression right = parseAnd();
            left = new BinaryOp(left, BinaryOp.Operator.OR, right);
        }
        
        return left;
    }
    
    private Expression parseAnd() {
        Expression left = parseNot();
        
        while (match(TokenType.AND)) {
            Expression right = parseNot();
            left = new BinaryOp(left, BinaryOp.Operator.AND, right);
        }
        
        return left;
    }
    
    private Expression parseNot() {
        if (match(TokenType.NOT)) {
            Expression operand = parseNot();
            return new UnaryOp(UnaryOp.Operator.NOT, operand);
        }
        
        return parseComparison();
    }
    
    private Expression parseComparison() {
        Expression left = parseAdditive();
        
        if (match(TokenType.EQ)) {
            Expression right = parseAdditive();
            return new BinaryOp(left, BinaryOp.Operator.EQ, right);
        } else if (match(TokenType.NE)) {
            Expression right = parseAdditive();
            return new BinaryOp(left, BinaryOp.Operator.NE, right);
        } else if (match(TokenType.LT)) {
            Expression right = parseAdditive();
            return new BinaryOp(left, BinaryOp.Operator.LT, right);
        } else if (match(TokenType.GT)) {
            Expression right = parseAdditive();
            return new BinaryOp(left, BinaryOp.Operator.GT, right);
        } else if (match(TokenType.LE)) {
            Expression right = parseAdditive();
            return new BinaryOp(left, BinaryOp.Operator.LE, right);
        } else if (match(TokenType.GE)) {
            Expression right = parseAdditive();
            return new BinaryOp(left, BinaryOp.Operator.GE, right);
        } else if (match(TokenType.IN)) {
            Expression right = parseAdditive();
            return new BinaryOp(left, BinaryOp.Operator.IN, right);
        } else if (match(TokenType.IS)) {
            Expression right = parseAdditive();
            return new BinaryOp(left, BinaryOp.Operator.IS, right);
        }
        
        return left;
    }
    
    private Expression parseAdditive() {
        Expression left = parseMultiplicative();
        
        while (match(TokenType.PLUS, TokenType.MINUS)) {
            Token op = previous();
            Expression right = parseMultiplicative();
            BinaryOp.Operator operator = op.is(TokenType.PLUS) ? 
                BinaryOp.Operator.ADD : BinaryOp.Operator.SUB;
            left = new BinaryOp(left, operator, right);
        }
        
        return left;
    }
    
    private Expression parseMultiplicative() {
        Expression left = parseUnary();
        
        while (match(TokenType.STAR, TokenType.SLASH, TokenType.DOUBLE_SLASH, TokenType.PERCENT)) {
            Token op = previous();
            Expression right = parseUnary();
            BinaryOp.Operator operator;
            if (op.is(TokenType.STAR)) operator = BinaryOp.Operator.MUL;
            else if (op.is(TokenType.SLASH)) operator = BinaryOp.Operator.DIV;
            else if (op.is(TokenType.DOUBLE_SLASH)) operator = BinaryOp.Operator.FLOOR_DIV;
            else operator = BinaryOp.Operator.MOD;
            left = new BinaryOp(left, operator, right);
        }
        
        return left;
    }
    
    private Expression parseUnary() {
        if (match(TokenType.PLUS)) {
            return new UnaryOp(UnaryOp.Operator.PLUS, parseUnary());
        }
        if (match(TokenType.MINUS)) {
            return new UnaryOp(UnaryOp.Operator.MINUS, parseUnary());
        }
        
        return parsePower();
    }
    
    private Expression parsePower() {
        Expression left = parsePostfix();
        
        if (match(TokenType.POWER)) {
            Expression right = parseUnary();
            return new BinaryOp(left, BinaryOp.Operator.POW, right);
        }
        
        return left;
    }
    
    private Expression parsePostfix() {
        Expression expr = parsePrimary();
        
        while (true) {
            if (match(TokenType.LPAREN)) {
                // 函数调用
                List<Expression> args = new ArrayList<>();
                if (!check(TokenType.RPAREN)) {
                    do {
                        args.add(parseExpression());
                    } while (match(TokenType.COMMA));
                }
                consume(TokenType.RPAREN, "Expected ')' after arguments");
                expr = new FunctionCall(expr, args);
                
            } else if (match(TokenType.LBRACKET)) {
                // 索引或切片访问
                Expression index = null;
                Expression start = null;
                Expression end = null;
                Expression step = null;
                
                if (!check(TokenType.COLON) && !check(TokenType.RBRACKET)) {
                    start = parseExpression();
                }
                
                if (match(TokenType.COLON)) {
                    // 切片
                    if (!check(TokenType.COLON) && !check(TokenType.RBRACKET)) {
                        end = parseExpression();
                    }
                    if (match(TokenType.COLON)) {
                        if (!check(TokenType.RBRACKET)) {
                            step = parseExpression();
                        }
                    }
                    consume(TokenType.RBRACKET, "Expected ']' after slice");
                    expr = new IndexAccess(expr, new SliceExpr(start, end, step));
                } else {
                    // 普通索引
                    consume(TokenType.RBRACKET, "Expected ']' after index");
                    expr = new IndexAccess(expr, start);
                }
                
            } else if (match(TokenType.DOT)) {
                // 属性访问
                Token attr = consume(TokenType.IDENTIFIER, "Expected attribute name");
                expr = new AttributeAccess(expr, attr.getValue());
                
            } else {
                break;
            }
        }
        
        return expr;
    }
    
    private Expression parsePrimary() {
        // Lambda
        if (match(TokenType.LAMBDA)) {
            return parseLambda();
        }
        
        // Literals
        if (match(TokenType.INTEGER)) {
            return new IntegerLiteral(Long.parseLong(previous().getValue()));
        }
        
        if (match(TokenType.FLOAT)) {
            return new FloatLiteral(Double.parseDouble(previous().getValue()));
        }
        
        if (match(TokenType.STRING)) {
            return new StringLiteral(previous().getValue());
        }
        
        if (match(TokenType.TRUE)) {
            return new BooleanLiteral(true);
        }
        
        if (match(TokenType.FALSE)) {
            return new BooleanLiteral(false);
        }
        
        if (match(TokenType.NONE)) {
            return new NoneLiteral();
        }
        
        if (match(TokenType.IDENTIFIER)) {
            return new Identifier(previous().getValue());
        }
        
        // List
        if (match(TokenType.LBRACKET)) {
            // 检查是否是列表推导式
            int savedPos = current;
            List<Expression> elements = new ArrayList<>();
            
            if (!check(TokenType.RBRACKET)) {
                Expression first = parseExpression();
                
                if (match(TokenType.FOR)) {
                    // 列表推导式: [expr for var in iterable]
                    Token var = consume(TokenType.IDENTIFIER, "Expected variable name");
                    consume(TokenType.IN, "Expected 'in' after variable");
                    Expression iterable = parseExpression();
                    
                    Expression condition = null;
                    if (match(TokenType.IF)) {
                        condition = parseExpression();
                    }
                    
                    consume(TokenType.RBRACKET, "Expected ']' after list comprehension");
                    return new ListComprehension(first, var.getValue(), iterable, condition);
                } else {
                    // 普通列表
                    elements.add(first);
                    while (match(TokenType.COMMA)) {
                        if (check(TokenType.RBRACKET)) break;
                        elements.add(parseExpression());
                    }
                }
            }
            consume(TokenType.RBRACKET, "Expected ']' after list elements");
            return new ListLiteral(elements);
        }
        
        // Dict
        if (match(TokenType.LBRACE)) {
            List<DictLiteral.DictEntry> entries = new ArrayList<>();
            if (!check(TokenType.RBRACE)) {
                do {
                    Expression key = parseExpression();
                    consume(TokenType.COLON, "Expected ':' after dict key");
                    Expression value = parseExpression();
                    entries.add(new DictLiteral.DictEntry(key, value));
                } while (match(TokenType.COMMA));
            }
            consume(TokenType.RBRACE, "Expected '}' after dict entries");
            return new DictLiteral(entries);
        }
        
        // Parenthesized expression or tuple
        if (match(TokenType.LPAREN)) {
            if (check(TokenType.RPAREN)) {
                consume(TokenType.RPAREN, "Expected ')'");
                return new TupleLiteral(new ArrayList<>());
            }
            
            Expression first = parseExpression();
            
            if (match(TokenType.COMMA)) {
                List<Expression> elements = new ArrayList<>();
                elements.add(first);
                
                if (!check(TokenType.RPAREN)) {
                    do {
                        elements.add(parseExpression());
                    } while (match(TokenType.COMMA));
                }
                
                consume(TokenType.RPAREN, "Expected ')' after tuple elements");
                return new TupleLiteral(elements);
            } else {
                consume(TokenType.RPAREN, "Expected ')' after expression");
                return first;
            }
        }
        
        throw new JPythonException("Unexpected token: " + peek());
    }
    
    private Expression parseLambda() {
        List<String> params = new ArrayList<>();
        if (!check(TokenType.COLON)) {
            do {
                params.add(consume(TokenType.IDENTIFIER, "Expected parameter name").getValue());
            } while (match(TokenType.COMMA));
        }
        consume(TokenType.COLON, "Expected ':' after lambda parameters");
        Expression body = parseExpression();
        return new LambdaExpr(params, body);
    }
    
    private Statement parseTry() {
        consume(TokenType.COLON, "Expected ':' after 'try'");
        consume(TokenType.NEWLINE, "Expected newline after ':'");
        List<Statement> tryBlock = parseBlock();
        
        List<TryStatement.ExceptClause> exceptClauses = new ArrayList<>();
        while (match(TokenType.EXCEPT)) {
            String exceptionType = null;
            String variable = null;
            
            if (!check(TokenType.COLON)) {
                exceptionType = consume(TokenType.IDENTIFIER, "Expected exception type").getValue();
                if (match(TokenType.AS)) {
                    variable = consume(TokenType.IDENTIFIER, "Expected variable name").getValue();
                }
            }
            
            consume(TokenType.COLON, "Expected ':' after except clause");
            consume(TokenType.NEWLINE, "Expected newline after ':'");
            List<Statement> exceptBody = parseBlock();
            exceptClauses.add(new TryStatement.ExceptClause(exceptionType, variable, exceptBody));
        }
        
        List<Statement> finallyBlock = null;
        if (match(TokenType.FINALLY)) {
            consume(TokenType.COLON, "Expected ':' after 'finally'");
            consume(TokenType.NEWLINE, "Expected newline after ':'");
            finallyBlock = parseBlock();
        }
        
        return new TryStatement(tryBlock, exceptClauses, finallyBlock);
    }
    
    private Statement parseRaise() {
        Expression exception = null;
        if (!check(TokenType.NEWLINE)) {
            exception = parseExpression();
        }
        consume(TokenType.NEWLINE, "Expected newline after raise");
        return new RaiseStatement(exception);
    }
    
    // Helper methods
    private boolean match(TokenType... types) {
        for (TokenType type : types) {
            if (check(type)) {
                advance();
                return true;
            }
        }
        return false;
    }
    
    private boolean check(TokenType type) {
        if (isAtEnd()) return false;
        return peek().is(type);
    }
    
    private Token advance() {
        if (!isAtEnd()) current++;
        return previous();
    }
    
    private boolean isAtEnd() {
        return peek().is(TokenType.EOF);
    }
    
    private Token peek() {
        return tokens.get(current);
    }
    
    private Token peekNext() {
        if (current + 1 < tokens.size()) {
            return tokens.get(current + 1);
        }
        return tokens.get(current);
    }
    
    private Token previous() {
        return tokens.get(current - 1);
    }
    
    private Token consume(TokenType type, String message) {
        if (check(type)) return advance();
        Token token = peek();
        throw new JPythonException(message, token);
    }
}
