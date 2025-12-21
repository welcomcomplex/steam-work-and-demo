package org.example;

import java.io.*;

public class Bufferinoutdemo7 {
    public static void main(String[] args) throws IOException {
        /*FileInputStream fis = new FileInputStream("a.txt");
        FileOutputStream fos = new FileOutputStream("b.txt");*/
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("a.txt"));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("b.txt"));
        int len;
        byte[] by = new byte[1024];
        while((len= bis.read(by)) != -1){
            bos.write(by,0,len);
        }
        bos.close();
        bis.close();

    }
}
