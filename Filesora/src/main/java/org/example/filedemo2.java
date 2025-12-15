package org.example;

import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class filedemo2 {
    public static void main(String[] args) {

    }
    //错误实列如下：递归不要放在过滤器里面
    /*public static File[] checkout(File fe){

        File[] frr = fe.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                if(pathname.isDirectory()){
                    checkout(pathname);
                }
                return pathname.isFile()&&pathname.getName().endsWith("txt");
            }
        });
        Set<File> collect = Arrays.stream(frr).collect(Collectors.toSet());

        return frr;
    }*/
}
