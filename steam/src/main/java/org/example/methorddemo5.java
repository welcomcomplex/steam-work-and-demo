package org.example;

import java.util.ArrayList;
import java.util.Collections;

public class methorddemo5 {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        Collections.addAll(arr,1,2,3,4,5,6,7);
        Integer[] array = arr.stream().toArray(Integer[]::new);

    }
}
