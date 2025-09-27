package org.cleancode;

import java.io.File;

public interface JavaFileAnalyzer {

    /**
     * Analyzes file's lines' width
     *
     * @param javaFile analyzed file
     * @throws Exception if file not found
     */
    void analyzeFile(File javaFile) throws Exception;

    /**
     * @return analyzed file's line count
     */
    int getLineCount();

    /**
     * @return analyzed file's max line width
     */
    int getMaxLineWidth();

    /**
     * @return analyzed file's widest line number
     */
    int getWidestLineNumber();

    /**
     * @return analyzed file's mean line width
     */
    double getMeanLineWidth();

    /**
     * @return analyzed file's median line width
     */
    int getMedianLineWidth();
}
