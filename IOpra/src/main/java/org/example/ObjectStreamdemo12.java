package org.example;

import java.io.*;
import java.util.ArrayList;

public class ObjectStreamdemo12 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Student s1 = new Student(12,"wd");
        Student s2 = new Student(11,"wwqd");
        Student s3 = new Student(16,"owxnwic");
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("c.txt"));
        /*oos.writeObject(s1);
        oos.writeObject(s2);
        oos.writeObject(s3);*/
        ArrayList<Student> arr = new ArrayList<>();
        arr.add(s1);
        arr.add(s2);
        arr.add(s3);
        oos.close();
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("c.txt"));
        /*Student s4 = (Student) ois.readObject();
        Student s5 = (Student) ois.readObject();
        Student s6 = (Student) ois.readObject();

        System.out.println(s4);
        System.out.println(s5);
        System.out.println(s6);*/
        ArrayList<Student> brr = new ArrayList<>();
        brr = (ArrayList<Student>) ois.readObject();
        for (Student student : brr) {
            System.out.println(student);
        }
        ois.close();
    }
}
