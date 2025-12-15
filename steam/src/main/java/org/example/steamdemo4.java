package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class steamdemo4 {
    public static void main(String[] args) {
        ArrayList<String> arr1 = new ArrayList<>();
        ArrayList<String> arr2 = new ArrayList<>();
        Collections.addAll(arr1,"zhansan,12","lisi,14","wangwu,15","zhaoliu,16");
        Collections.addAll(arr2,"yanghansan,12","zhanglisi,14","yangwangwu,15","lizhaoliu,16");
        /*List<Actor> collect = Stream.concat(arr1.stream().filter(s -> s.startsWith("z")).limit(2)
                , arr2.stream().filter(s -> s.startsWith("y")).skip(1)).map(new Function<String, Actor>() {

            @Override
            public Actor apply(String s) {
                Actor ac = new Actor();

                String[] parts = s.split(",");
                ac.setName(parts[0]);
                ac.setAge(Integer.parseInt(parts[1]));
                return ac;
            }
        }).collect(Collectors.toList());*/
        List<Actor> collect = Stream.concat(arr1.stream().filter(s -> s.startsWith("z")).limit(2)
                , arr2.stream().filter(s -> s.startsWith("y")).skip(1)).map(Actor::new).collect(Collectors.toList());

    }
}
