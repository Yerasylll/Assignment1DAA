package com.company.metrics;

public class Metrics {
    private long comparisons = 0;
    private long startTimeMillis = 0;
    private long endTimeMillis = 0;

    private int currentDepth = 0;
    private int maxDepth = 0;

    // elapsed time
    public void startTimer()
    {
        startTimeMillis = System.currentTimeMillis();
    }
    public void stopTimer() {
        endTimeMillis = System.currentTimeMillis();
    }
    public double elapsedTimeInMillis() {
        return (endTimeMillis - startTimeMillis);
    }

    // comparisons
    public void incComparisons() {
        comparisons++;
    }
    public void incComparisons(long delta) {
        comparisons += delta;
    }
    public long getComparisons() {
        return comparisons;
    }

    // recursion depth
    public void enterRecursive() {
        currentDepth++;
        if (currentDepth > maxDepth) {
            maxDepth = currentDepth;
        }
    }
    public void exitRecursive() {
        if(currentDepth > 0) currentDepth--;
    }
    public int getMaxDepth() {
        return maxDepth;
    }

    // reset counter
    public void reset() {
        comparisons = 0;
        startTimeMillis = 0;
        endTimeMillis = 0;
        currentDepth = 0;
        maxDepth = 0;
    }
}
