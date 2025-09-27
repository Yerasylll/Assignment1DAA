package com.company.sorts;

import com.company.metrics.Metrics;

public class MergeSort {
    private MergeSort() {}

    public static final int CUTOFF = 32;

    public static void sort(int[] a, Metrics metric) {
        if (a == null || a.length <= 1) return;
        int[] aux = new int[a.length];
        metric.startTimer();
        metric.enterRecursive();

        try {
            sortRange(a, aux, 0, a.length - 1, metric);
        } finally {
            metric.exitRecursive();
            metric.stopTimer();
        }
    }

    private static void sortRange(int[] a, int[] aux, int lo, int hi, Metrics metric) {
        if (lo >= hi) return;
        int len = hi - lo + 1; //

        if (len <= CUTOFF) {
            insertionSort(a, lo, hi, metric);
            return;
        }

        int mid = lo + (hi - lo) / 2; //

        metric.enterRecursive();
        sortRange(a, aux, lo, mid, metric);
        metric.exitRecursive();

        metric.enterRecursive();
        sortRange(a, aux, mid + 1, hi, metric);
        metric.exitRecursive();

        merge(a, aux, lo, mid, hi, metric);
    }

    private static void insertionSort(int[] a, int lo, int hi, Metrics metric) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= lo) {
                metric.incComparisons();
                if (a[j] > key) {
                    a[j + 1] = a[j];
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = key;
        }
    }

    private static void merge(int[] a, int[] aux, int lo, int mid, int hi, Metrics metric) {
        // copy to aux
        for (int k = lo; k <= hi; k++) {
            aux[k] = a[k];
        }

        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) {
            metric.incComparisons();
            if (aux[i] < aux[j]) {
                a[k++] = aux[i++];
            } else {
                a[k++] = aux[j++];
            }
        }
        while (i <= mid) {
            a[k++] = aux[i++];
        }
        while (j <= hi) {
            a[k++] = aux[j++];
        }
    }

    public static boolean isSorted(int[] arr) {
        if(arr == null || arr.length <= 1) return true;
        for(int i = 1; i < arr.length; i++) {
            if(arr[i-1] > arr[i]) return false;
        }

        return true;
    }


}