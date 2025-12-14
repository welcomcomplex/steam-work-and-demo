package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class streamdemo2 {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<>();
        Collections.addAll(arr, "张三-12", "李四-13", "王五-14", "赵六-15");
        arr.stream().map(s -> Integer.parseInt(s.split("-")[1])).forEach(s -> System.out.println(s));
        arr.stream().distinct().toArray(v -> new String[v]);
        List<String> stringList = Arrays.asList("hello", "world", "java", "stream");

        Map<String, String> uniqueMap = stringList.stream()
                .collect(Collectors.toMap(
                        str -> str.substring(0, 1),       // 以首字母作为键
                        str -> str,                       // 字符串本身作为值
                        (existing, replacement) -> existing  // 遇到重复键时保留第一个
                ));
    }
}

