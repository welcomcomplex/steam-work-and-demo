package org.example;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class methoddemo3 {
    public static void main(String[] args) {
        HashSet<String> hp = new HashSet<>();
        Collections.addAll(hp,"张三，23","李四，24","王五，25","赵六，26");
        Student[] array = hp.stream().map(Student::new).toArray(Student[]::new);
        Set<Student> collect = Arrays.stream(array).collect(Collectors.toSet());
        String[] array1 = collect.stream().map(new methoddemo3()::apply).toArray(String[]::new);

    }
    public String apply(Student student) {
        return student.getName() ;
    }

}
