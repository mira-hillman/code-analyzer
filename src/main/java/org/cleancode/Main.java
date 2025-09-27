package org.cleancode;

import java.io.File;
import java.util.List;

public class Main {

    static void main() throws Exception {

        File file = new File(".");
        List<File> javaFiles = CodeAnalyzer.findJavaFiles(file);

        for(File f: javaFiles) {
            System.out.println(f);
        }

        for(File javaFile: javaFiles) {
            System.out.println();
            JavaFileAnalyzer analyzer = new CodeAnalyzer();
            analyzer.analyzeFile(javaFile);
            System.out.println("Файл: " + javaFile);
            System.out.println("Количество строк: " + analyzer.getLineCount());
            System.out.println("Средняя длина строки: " + analyzer.getMeanLineWidth() + " символов");
            System.out.println("Самая длинная строка: " + analyzer.getMaxLineWidth() + " символов");
            System.out.println("Самая длинная строка №: " + analyzer.getWidestLineNumber());
            System.out.println("Медианная длина строка: " + analyzer.getMedianLineWidth() + " символов");
        }
    }
}
