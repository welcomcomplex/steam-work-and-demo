package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;

public class methorddemo1 {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<>();
        Collections.addAll(arr,"1","2","3","4","5");
        arr.stream().map(Integer ::parseInt).forEach(s-> System.out.println(s));
    }
}
