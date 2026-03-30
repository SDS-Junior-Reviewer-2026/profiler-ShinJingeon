package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class BubbleSort implements SortServiceLib {
    private int changeCnt = 0;

    public void sort(ArrayList<Integer> arr) {
        changeCnt = 0;
        int n = arr.size();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr.get(j) > arr.get(j + 1)) {
                    changeCnt++;
                    int temp = arr.get(j);
                    arr.set(j, arr.get(j + 1));
                    arr.set(j + 1, temp);
                }
            }
        }
    }

    public int getChangeCnt() {
        return changeCnt;
    }

//    public static void main(String[] args) {
//        BubbleSort sort = new BubbleSort();
//        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5, 2, 1, 3, 1, 2, 6, 9));
//        sort.sort(arr);
//        System.out.println("정렬 결과: " + arr);
//        System.out.println("교환 횟수: " + sort.getChangeCnt());
//    }
}