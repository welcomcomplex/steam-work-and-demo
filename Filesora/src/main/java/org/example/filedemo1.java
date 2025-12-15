package org.example;

import java.io.File;
import java.io.FileFilter;
import java.io.IOException;

public class filedemo1 {
    public static void main(String[] args) throws IOException {
        String str = "D:\\heima\\filepra";
        File f1 = new File(str);
        File f2 = new File(f1,"abc.txt");
        long time = f2.lastModified();
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = sdf.format(new java.util.Date(time));
        File fe1 = new File("D:\\heima\\filepra\\a.txt");
        fe1.createNewFile();

    }
    public static boolean checkout(File fe){
        if(!fe.isDirectory()){
            return false;
        }
        File[] frr = fe.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                return pathname.isFile()&&pathname.getName().endsWith("txt");
            }
        });
        if(frr.length == 0){
            return false;
        }else {
            return true;
        }
    }
}
