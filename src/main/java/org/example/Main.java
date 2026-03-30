package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // TODO : Profiler 실행해보기

        // Sample List
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5, 5, 4, 4, 3, 3, 2, 2, 1, 1));

        // Factory
        SortServiceFactory sortServiceFactory = new SortServiceFactory();

        // Profiler, Setting Data
        Profiler profiler = new Profiler();

        // Testing Selection Sort
        System.out.println("Selection Sort Test");
        profiler.setData(arr);
        profiler.setLib(sortServiceFactory.createSortServiceLib(SortServiceFactory.SELECTION_SORT));
        profiler.runLib();
        profiler.showResult();


        // Testing Bubble Sort
        System.out.println("Bubble Sort Test");
        profiler.setData(arr);
        profiler.setLib(sortServiceFactory.createSortServiceLib(SortServiceFactory.BUBBLE_SORT));
        profiler.runLib();
        profiler.showResult();

        // Testing Insertion Sort
        System.out.println("Insertion Sort Test");
        profiler.setData(arr);
        profiler.setLib(sortServiceFactory.createSortServiceLib(SortServiceFactory.INSERTION_SORT));
        profiler.runLib();
        profiler.showResult();

    }
}