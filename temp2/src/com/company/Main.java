package com.company;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParseResult;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.ast.stmt.*;

import java.awt.*;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Main {

    public static void main(String[] args){
        System.out.println("Hello world");
        CompilationUnit cu = CreateCompilationUnit("/home/ubuntu/temp2/src/com/company/CSGradMath.java");
        // you can use a simple for loop instead for each
        cu.getTypes().forEach(x -> {
                System.out.println(x);
                if(x.getName().asString().equals("CSGradMath")) {
                    x.getMembers().forEach(y -> {
                        if(y.isMethodDeclaration()){
                            if(y.asMethodDeclaration().getName().asString().equals("booleanMehtod")  ){
                                System.out.println("Inside booleanMethod method");
                                System.out.println("Now get all the statements");
                                BlockStmt booleanMethodBlock = y.asMethodDeclaration().getBody().get();
                                for(int i = 0; i < booleanMethodBlock.getStatements().size(); i++){
                                    Statement s =  booleanMethodBlock.getStatements().get(i);
                                    if(s.isIfStmt()){
                                        IfStmt ifStmt = (IfStmt)s;
                                        Statement thenPart =  ifStmt.getThenStmt();
                                        if(thenPart.isBlockStmt()){
                                            System.out.println("Inside if part");
                                            BlockStmt thenBlockStmt = (BlockStmt)thenPart;
                                            NodeList<Statement> thenStatementsList =  thenBlockStmt.getStatements();
                                            for (Statement thenStmt: thenStatementsList
                                                 ) {
                                                if(thenStmt.isExpressionStmt()){
                                                    ExpressionStmt e = thenStmt.asExpressionStmt();
                                                    System.out.println(e.getExpression().toString()) ;
                                                }
                                                else if(thenStmt.isReturnStmt()){

                                                    ReturnStmt r =  thenStmt.asReturnStmt();
                                                    System.out.println(r.toString());
                                                    System.out.print("How to modify the reutrn statement");
                                                    ExpressionStmt e2 = new ExpressionStmt();

                                                    // set up the expression statement correctly. make it return false.
                                                    //r.setExpression(e2.getExpression());
                                                }

                                            }
                                        }

                                    }
                                }

                            }
                        }
                    });
                }
        });
    }

    public static CompilationUnit CreateCompilationUnit(String fullClassPath){
        FileInputStream in = null;
        String fullPath = fullClassPath;
        CompilationUnit cu = null;
        try {
            String current = new java.io.File(".").getCanonicalPath();
            //Debugger.log("Current dir:" + current);
        } catch (Exception ex2) {
            return null;

        }

        try {
            in = new FileInputStream(fullPath);
        } catch (FileNotFoundException fex) {
            //Debugger.log("file not found");
            return null;

        }

        try {
            // parse the file
            JavaParser parser = new JavaParser();
            ParseResult<CompilationUnit> compilationUnitParseResult = parser.parse(in);
            cu =  compilationUnitParseResult.getResult().get();

        } catch (Exception ex) {
            //Debugger.log(ex);
        } finally {
            try {
                in.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

        }
        return cu;
    }
}
