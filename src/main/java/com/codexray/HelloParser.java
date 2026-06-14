package com.codexray;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.ImportDeclaration;
import java.io.File;
import java.util.List;

public class HelloParser {

    public static void main(String[] args) throws Exception {

        // Point at a .java file — hardcode the path for now
        File file = new File("sample-repos/AuthService.java");

        // Parse it into an AST
        CompilationUnit cu = StaticJavaParser.parse(file);

        // Extract class names
        List<ClassOrInterfaceDeclaration> classes =
            cu.findAll(ClassOrInterfaceDeclaration.class);

        System.out.println("=== CLASSES ===");
        for (ClassOrInterfaceDeclaration cls : classes) {
            System.out.println("  " + cls.getNameAsString());
        }

        // Extract method names
        List<MethodDeclaration> methods =
            cu.findAll(MethodDeclaration.class);

        System.out.println("\n=== METHODS ===");
        for (MethodDeclaration m : methods) {
            System.out.println("  " + m.getNameAsString() +
                "()  params: " + m.getParameters().size());
        }

        // Extract imports — these become dependency graph edges later
        List<ImportDeclaration> imports =
            cu.findAll(ImportDeclaration.class);

        System.out.println("\n=== IMPORTS ===");
        for (ImportDeclaration imp : imports) {
            System.out.println("  " + imp.getNameAsString());
        }

        // Line count
        long loc = cu.getRange().map(r -> r.end.line).orElse(0);
        System.out.println("\n=== METRICS ===");
        System.out.println("  LOC: " + loc);
        System.out.println("  Methods: " + methods.size());
    }
}