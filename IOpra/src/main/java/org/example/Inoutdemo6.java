package org.example;

import java.io.*;

public class Inoutdemo6 {
    public static void main(String[] args) throws IOException {
        File fl = new File("a.txt");
        File fw = new File("b");
        // 检查源文件是否存在
        if (!fl.exists()) {
            System.out.println("源文件不存在");
            return;
        }
        copy(fl,fw);
    }
    public static void copy(File r1,File w1) throws IOException {
        // 修复：添加空指针检查，防止r1为空时报错
        if (r1 == null || !r1.exists()) {
            return;
        }
        
        // 确保目标目录存在
        if (!w1.exists()) {
            w1.mkdirs();
        }
        
        File[] frr = r1.listFiles();
        // 修复：添加空指针检查，防止listFiles()返回null
        if (frr == null) {
            return;
        }
        
        for (File file : frr) {
            // 修复：目标文件路径应该包含原文件名，而不是直接使用目标目录
            File targetFile = new File(w1, file.getName());
            
            if(file.isFile()){
                FileInputStream fis = new FileInputStream(file);
                // 修复：输出流应该指向具体的文件，而不是目录
                FileOutputStream fos = new FileOutputStream(targetFile);
                byte[] by = new byte[1024*1024*5];
                int temp;
                while ((temp = fis.read(by)) != -1){
                    fos.write(by,0,temp);
                }
                fos.close();
                fis.close();
            }else {
                // 修复：递归调用时，目标应该是目标目录下的子目录
                copy(file, targetFile);
            }
        }
        
    }
}
