package com.company.metrics;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class CsvWriter {
    public static void writeToCsv(String path,
                                  String algorithm,
                                  int n,
                                  int trial,
                                  Metrics metrics) throws IOException {
        // Ensure the parent directory exists
        File file = new File(path);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();  // Create the directories if they don't exist
        }

        boolean writeHeader = false;
        if (!file.exists()) {
            writeHeader = true;
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(file, true))) {
            if (writeHeader) {
                pw.println("algorithm,n,trial,elapsed_ms,comparisons,maxDepth");
            }
            pw.printf("%s,%d,%d,%.4f,%d,%d%n",
                    algorithm, n, trial, metrics.elapsedTimeInMillis(),
                    metrics.getComparisons(), metrics.getMaxDepth());
        }
    }
}
