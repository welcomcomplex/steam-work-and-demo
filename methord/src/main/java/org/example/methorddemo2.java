package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Predicate;

public class methorddemo2 {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<>();
        Collections.addAll(arr,"张无忌","周芷若","赵敏","张三丰","姜子牙");
        arr.stream().filter(new methorddemo2() ::test).forEach(s -> System.out.println(s));
    }

    public boolean test(String s) {
        return s.startsWith("张") && s.length() ==3;
    }
}
