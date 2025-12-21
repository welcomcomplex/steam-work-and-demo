package org.example;

import java.io.*;
import java.util.Map;
import java.util.TreeMap;

public class allprademo9 {
    public static void main(String[] args) throws IOException {
        // 使用try-with-resources确保资源被正确关闭
        try (BufferedReader br = new BufferedReader(new FileReader("a.txt"));
             BufferedWriter bw = new BufferedWriter(new FileWriter("b.txt"))) {
            
            TreeMap<String, Integer> tmap = new TreeMap<>();
            String str;
            while ((str = br.readLine()) != null) {
                String[] data = str.split("\\.");
                // 添加检查确保split返回了足够的元素，避免ArrayIndexOutOfBoundsException
                if (data.length >= 2) {
                    tmap.put(data[1], Integer.parseInt(data[0]));
                }
            }

            // 使用传统循环替代匿名内部类，避免在lambda表达式中处理checked异常
            for (Map.Entry<String, Integer> entry : tmap.entrySet()) {
                bw.write(entry.getKey() + "." + entry.getValue());
                bw.newLine();
            }
        } catch (IOException e) {
            // 更好地处理IO异常
            System.err.println("文件操作出现错误: " + e.getMessage());
            e.printStackTrace();
        }
        // 移除了手动调用close()方法，因为try-with-resources会自动处理
    }
}