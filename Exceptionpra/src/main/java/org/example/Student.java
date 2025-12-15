package org.example;

public class Student {


    public static void main(String[] args) {
        int[] arr = {0,1,2,3,4};
        try{
            System.out.println(arr[10]);
            System.out.println(arr[2] / arr[0]);
        } catch (ArithmeticException e) {
            System.out.println("1");
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("2");
        }
        try {
            System.out.println(arr[10]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}


