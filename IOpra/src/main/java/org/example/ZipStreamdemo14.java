package org.example;

import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public class ZipStreamdemo14 {
    public static void main(String[] args) {
        File file = new File("\"D:\\heima\\filepra.zip\"");
        File dest = new File("\"D:\\heima\"");

    }
    public static void onzip(File file,File dest) throws IOException {
        ZipInputStream zop = new ZipInputStream(new FileInputStream(file));
        ZipEntry zipe ;
        while((zipe = zop.getNextEntry()) != null){
            if(zipe.isDirectory()){
                File f1 = new File(dest,zipe.toString());
                f1.mkdirs();
            }else{
                FileOutputStream fos = new FileOutputStream(new File(dest,zipe.toString()));
                int b ;
                while ((b = zop.read()) != -1){
                    fos.write(b);
                }
                fos.close();
                zop.closeEntry();
            }
        }
        zop.close();
    }
}
