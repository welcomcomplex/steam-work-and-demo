package org.example;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Iodemo1 {
    public static void main(String[] args) throws IOException {
        FileOutputStream qos = new FileOutputStream("a.txt",true);
        String str = "hello world";
        qos.write(str.getBytes(StandardCharsets.UTF_8));
        qos.write("\r\n".getBytes(StandardCharsets.UTF_8));

        qos.close();
    }
}
