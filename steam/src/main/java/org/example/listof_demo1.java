package org.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class listof_demo1 {
    public static void main(String[] args) {
        //list and set and map 不可修改一般都是.of
        //但是map的不可变集合只能有十对键值对
        //这个时候直接用copyof就可以了
        List<String> list1 = List.of("111","1e1d1d");
        Set<String> set1 = Set.of("111","12314");
        Map<Integer,String> map1 = Map.of(1,"112");
        map1.forEach((i,j) -> System.out.println("k = " + i + " V = " + j));
        HashMap<Integer,Integer> map2 = new HashMap<>();
        map2.put(1,2);
        map2.put(2,3);
        Set<Map.Entry<Integer, Integer>> entries = map2.entrySet();
        Map.Entry[] array = entries.toArray(new Map.Entry[0]);
        Map map = Map.ofEntries(array);


    }
}
