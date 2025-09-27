package com.assignment1.sorts;

import com.company.metrics.CsvWriter;

import com.company.metrics.Metrics;
import com.company.sorts.MergeSort;
import org.junit.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class MergeSortTest {
    private static final String OUT = "metrics/tests_mergesort.csv";

    @Test
    public void testRandomSmall() throws IOException {
        Random rand = new Random(42);
        for(int n = 0; n < 200; n += 7) {
            int[] arr = new int[n];
            for(int i = 0; i < n; i++) {
                arr[i] = rand.nextInt(1000) - 500;
            }
            Metrics m = new Metrics();
            MergeSort.sort(arr, m);
            assertTrue(MergeSort.isSorted(arr), "should be sorted (n=)" + n + ")" );
            CsvWriter.writeToCsv(OUT, "MergeSortTest", n, 1, m);
        }
    }

    @Test
    public void testSortedAndReverse() throws IOException {
        int[] a = new int[1000];
        for(int i = 0; i < a.length; i++) {
            a[i] = i;
        }
        Metrics m1 = new Metrics();
        MergeSort.sort(a, m1);
        assertTrue(MergeSort.isSorted(a));
        CsvWriter.writeToCsv(OUT, "MergeSortTest", a.length, 1, m1);

        int[] b = new int[1000];
        for(int i = 0; i < b.length; i++) {
            b[i] = b.length - i;
        }
        Metrics m2 = new Metrics();
        MergeSort.sort(b, m2);
        assertTrue(MergeSort.isSorted(b));
        CsvWriter.writeToCsv(OUT, "MergeSortTest", b.length, 2, m2);
    }

    @Test
    public void testAgainstJavaSort() throws IOException {
        Random rand = new Random(123);
        for(int n : new int[] {1, 2, 3, 5, 10, 32, 100, 512, 1024}) {
            int[] a = new int[n];
            for(int i = 0; i < n; i++) {
                a[i] = rand.nextInt();
            }
            int[] copy = Arrays.copyOf(a, a.length);

            Metrics m = new Metrics();
            MergeSort.sort(a, m);

            Arrays.sort(copy);
            assertArrayEquals(copy, a);
            CsvWriter.writeToCsv(OUT, "MergeSortTest", n, 3, m);
        }
    }
}
