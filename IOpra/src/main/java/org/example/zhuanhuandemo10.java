package org.example;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;

import static java.nio.charset.Charset.*;

public class zhuanhuandemo10 {
public static void main(String[] args) throws IOException {
        FileReader fr = new FileReader("D:\\heima\\dada.txt",Charset.forName("GBK"));
        char[] ch = new char[10];
        int len;
        while((len = fr.read(ch)) != -1){
            System.out.print(new String(ch, 0, len));
        }
        fr.close();}
        Student o = new Student();
    }
