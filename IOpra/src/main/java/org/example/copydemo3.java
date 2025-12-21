package org.example;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class copydemo3 {
    public static void main(String[] args) throws IOException {
        FileInputStream fis = new FileInputStream("a.txt");
        FileOutputStream fos = new FileOutputStream("b.txt");
        int b  = 0;
        byte[]  bytes = new byte[1024 *1024 *5];
        long time = System.currentTimeMillis();
        /*while((b = fis.read()) != -1){
            fos.write(b);
        }*/
        while ((b= fis.read(bytes)) != -1){
            fos.write(bytes,0,b);
        }
        fos.close();
        fis.close();
        time = System.currentTimeMillis() - time;
        System.out.println(time);
    }
}
