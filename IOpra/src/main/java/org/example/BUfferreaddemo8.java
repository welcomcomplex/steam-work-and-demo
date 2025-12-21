package org.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class BUfferreaddemo8 {
    public static void main(String[] args) throws IOException {
        BufferedReader bir = new BufferedReader(new FileReader("a.txt"));
        BufferedWriter bow = new BufferedWriter(new FileWriter("b.txt", true));
        String line ;
        while ((line = bir.readLine()) != null){
            bow.write(line);
            bow.newLine();
        }
        bow.close();
        bir.close();
    }
}
