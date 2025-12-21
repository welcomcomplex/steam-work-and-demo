package org.example;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Inoutdemo2 {
    public static void main(String[] args) throws IOException {
        FileInputStream qis = new FileInputStream("a.txt");
        int b =0;
        while ((b = qis.read()) != -1){
            System.out.println((char)b);
        }
        qis.close();
    }
}
