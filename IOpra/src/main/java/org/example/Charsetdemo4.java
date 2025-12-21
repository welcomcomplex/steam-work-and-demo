package org.example;

public class Charsetdemo4 {
    public static void main(String[] args) {
        String str = "爱春季汽车";
        byte[] bt = str.getBytes();
        System.out.println(new String(bt));
    }
}
