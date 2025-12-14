package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class streamdeno3 {
    public static void main(String[] args) {
        HashSet<Integer> hp1 = new HashSet<>();
        Collections.addAll(hp1,1,2,3,4,5,6,7,8,9);
        Set<Integer> collect = hp1.stream().filter(s -> s % 2 == 0).collect(Collectors.toSet());
        System.out.println(collect);
        ArrayList<String> arr = new ArrayList<>();
        Collections.addAll(arr,"zhangsan,12","lisi,13","wangwu,14","zhaoliu,15");
        Map<String, String> collect1 = arr.stream().filter(s -> Integer.parseInt(s.split(",")[1]) >= 13)
                .collect(Collectors.toMap(str -> str.split(",")[0],
                        str -> str.split(",")[1]));
        System.out.println(collect1);

    }
}
