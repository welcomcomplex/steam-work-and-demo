package org.example;

import java.io.*;

public class Convertdemo11 {
    public static void main(String[] args) throws IOException {
        BufferedReader imr = new BufferedReader(new InputStreamReader(new FileInputStream("a.txt")));
        String b;
        while((b = imr.readLine()) != null){
            System.out.println(b);
        }
        imr.close();
    }
}
