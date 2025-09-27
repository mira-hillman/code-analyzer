package org.cleancode;

import java.util.*;

public class LineWidthHistogram {
    private final List<Integer> widths;
    private final Map<Integer, Integer> lineCountToLineSize;

    public LineWidthHistogram() {
        widths = new ArrayList<>();
        lineCountToLineSize = new HashMap<>();
    }

    public void addLine(int lineSize, int lineCount) {
        widths.add(lineSize);
        lineCountToLineSize.put(lineCount, lineSize);
    }

    public List<Integer> getLinesForWidth(int width) {
        List<Integer> lines = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : lineCountToLineSize.entrySet()) {
            Integer lineCount = e.getKey();
            Integer lineSize = e.getValue();
            if (lineSize == width) {
                lines.add(lineCount);
            }
        }
        return lines;
    }

    public Set<Integer> getWidths() {
        return new HashSet<>(widths);
    }
}
