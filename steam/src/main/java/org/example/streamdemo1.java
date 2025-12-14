package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;
import java.util.stream.Stream;

public class streamdemo1 {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<>();
        arr.add("张三");
        arr.add("李四");
        arr.add("王五");
        arr.add("赵六");
        arr.stream().filter(name -> name.startsWith("张")).filter(name -> name.length() == 3).forEach(name-> System.out.println(name));
        HashMap<Integer,Integer> hp1 = new HashMap<>();
        hp1.put(1,2);
        Set<Integer> integers = hp1.keySet();
        Stream<String> stream = arr.stream();
        int[] arr1 = {1,2,3,4};
        Arrays.stream(arr1).forEach(s-> System.out.println(s));


    }
}
