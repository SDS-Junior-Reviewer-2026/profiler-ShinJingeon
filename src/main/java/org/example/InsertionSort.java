package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class InsertionSort implements SortServiceLib {
    private int changeCnt = 0;

    public void sort(ArrayList<Integer> arr) {
        changeCnt = 0;
        int n = arr.size();

        for (int i = 1; i < n; i++) {
            int key = arr.get(i);
            int j = i - 1;

            while (j >= 0 && arr.get(j) > key) {
                changeCnt++; // 이동 발생
                arr.set(j + 1, arr.get(j));
                j--;
            }
            // 적절한 위치에 쏙 삽입
            arr.set(j + 1, key);
        }
    }

    public int getChangeCnt() {
        return changeCnt;
    }
    public static void main(String[] args) {
        SelectionSort sort = new SelectionSort();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5, 2, 1, 3, 1, 2, 6, 9));
        sort.sort(arr);
        System.out.println("정렬 결과: " + arr);
        System.out.println("교환 횟수: " + sort.getChangeCnt());
    }

}