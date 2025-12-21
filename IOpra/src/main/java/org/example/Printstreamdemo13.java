package org.example;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

public class Printstreamdemo13 {
    public static void main(String[] args) throws FileNotFoundException {
        PrintStream ps = new PrintStream(new FileOutputStream("d.txt"));
        ps.println("wffwf");
        ps.println(12);
        ps.close();
    }
}
