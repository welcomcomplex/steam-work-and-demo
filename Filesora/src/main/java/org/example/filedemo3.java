package org.example;

import java.io.File;
import java.util.HashMap;

public class filedemo3 {
    public static void main(String[] args) {
        HashMap<String,Integer> count = new HashMap<>();
        count.put("txt",0);
        count.put("doc",0);
        count.put("jpg",0);
        sumprint(new File("D:\\heima"),count);
        count.forEach((i,j) -> System.out.println(i + " = " + j));
    }



    public static void sumprint(File fe, HashMap<String,Integer> count)
    {

        int temp = 0;
        File[] frr = fe.listFiles();
        for (File file : frr) {
            if (file.isFile()) {
                if (file.getName().endsWith("txt")) {
                    temp = count.get("txt");
                    temp++;
                    count.put("txt", temp);
                }
                if (file.getName().endsWith("doc")) {
                    temp = count.get("doc");
                    temp++;
                    count.put("doc", temp);
                }
                if (file.getName().endsWith("jpg")) {
                    temp = count.get("jpg");
                    temp++;
                    count.put("jpg", temp);
                }
            } else {
                sumprint(file,count);
            }

        }

    }
}
