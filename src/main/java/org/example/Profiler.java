package org.example;

import java.util.ArrayList;

public class Profiler {
    // TODO : Profiler 구현

    private ArrayList<Integer> data;
    private SortServiceLib sortServiceLib;

    public Profiler() {}

    public void setData(ArrayList<Integer> data) {
        this.data = new ArrayList<>();
        this.data.addAll(data);
    }

    public void setLib(SortServiceLib sortServiceLib) {
        this.sortServiceLib = sortServiceLib;
    }

    public void runLib() {
        sortServiceLib.sort(data);
    }

    public void showResult() {
        System.out.println("정렬 결과: " + data.toString());
        System.out.println("Swap 횟수: " + sortServiceLib.getChangeCnt());
    }
}
