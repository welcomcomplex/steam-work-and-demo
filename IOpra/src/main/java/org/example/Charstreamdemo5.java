package org.example;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Charstreamdemo5 {
    public static void main(String[] args) throws IOException {
       /* FileReader for = new FileReader("a.txt");
        char[] ch = new char[100];
        int temp;
        while((temp = for.read(ch)) != -1){
            System.out.print(new String(ch, 0, temp));
        }
        fr.close();*/
        FileWriter fw = new FileWriter("a.txt");
        String str = "i上次你为难";
        char[] ch2 = str.toCharArray();
        int b;
        fw.write(ch2);
        fw.close();

        }

    }

