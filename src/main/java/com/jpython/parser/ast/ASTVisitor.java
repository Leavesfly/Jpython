package com.jpython.parser.ast;

/**
 * 访问者接口 - 用于遍历AST
 */
public interface ASTVisitor<T> {
    // 表达式
    T visitIntegerLiteral(IntegerLiteral node);
    T visitFloatLiteral(FloatLiteral node);
    T visitStringLiteral(StringLiteral node);
    T visitBooleanLiteral(BooleanLiteral node);
    T visitNoneLiteral(NoneLiteral node);
    T visitIdentifier(Identifier node);
    T visitBinaryOp(BinaryOp node);
    T visitUnaryOp(UnaryOp node);
    T visitListLiteral(ListLiteral node);
    T visitDictLiteral(DictLiteral node);
    T visitTupleLiteral(TupleLiteral node);
    T visitFunctionCall(FunctionCall node);
    T visitIndexAccess(IndexAccess node);
    T visitAttributeAccess(AttributeAccess node);
    T visitSlice(SliceExpr node);
    T visitLambda(LambdaExpr node);
    T visitListComprehension(ListComprehension node);
    
    // 语句
    T visitExpressionStatement(ExpressionStatement node);
    T visitAssignment(Assignment node);
    T visitMultipleAssignment(MultipleAssignment node);
    T visitIfStatement(IfStatement node);
    T visitWhileStatement(WhileStatement node);
    T visitForStatement(ForStatement node);
    T visitFunctionDef(FunctionDef node);
    T visitClassDef(ClassDef node);
    T visitReturnStatement(ReturnStatement node);
    T visitPassStatement(PassStatement node);
    T visitBreakStatement(BreakStatement node);
    T visitContinueStatement(ContinueStatement node);
    T visitImportStatement(ImportStatement node);
    T visitFromImportStatement(FromImportStatement node);
    T visitTryStatement(TryStatement node);
    T visitRaiseStatement(RaiseStatement node);
    T visitProgram(Program node);
}
