package org.example;

public class SortServiceFactory {

    public static String SELECTION_SORT = "SelectionSort";
    public static String BUBBLE_SORT = "BubbleSort";
    public static String INSERTION_SORT = "InsertionSort";

    public SortServiceLib createSortServiceLib(String name) {
        if (SELECTION_SORT.equals(name)) {
            return new SelectionSort();
        } else if (BUBBLE_SORT.equals(name)) {
            return new BubbleSort();
        } else if (INSERTION_SORT.equals(name)) {
            return new InsertionSort();
        } else {
            return null;
        }
    }
}
