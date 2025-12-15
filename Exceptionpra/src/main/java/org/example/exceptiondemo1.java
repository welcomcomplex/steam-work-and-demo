package org.example;

import java.util.Scanner;

public class exceptiondemo1 {
    public static void main(String[] args) {
        check();
    }
    
    public static void check(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名和年龄（用逗号分隔）：");
        String str = sc.nextLine();
        String[] part = str.split(",");
        
        // 添加退出条件
        if (str.equals("exit")) {
            System.out.println("程序退出");
            return;
        }
        
        // 检查输入是否包含两个部分
        if (part.length != 2) {
            System.out.println("输入格式错误，请重新输入（格式：用户名,年龄），输入'exit'退出");
            check();
            return;
        }
        
        try {
            // 检查用户名长度
            if(part[0].length() >= 3 && part[0].length() <= 10){
                System.out.println("用户名验证通过");
            } else {
                throw new IllegalArgumentException("用户名长度必须在3-10个字符之间");
            }
            
            // 检查年龄
            int age = Integer.parseInt(part[1]);
            if(age >= 18 && age <= 40){
                System.out.println("年龄验证通过");
            } else {
                throw new IllegalArgumentException("年龄必须在18-40岁之间");
            }
        } catch (NumberFormatException e) {
            System.out.println("年龄必须是数字，请重新输入，输入'exit'退出");
            check();
        } catch (IllegalArgumentException e) {
            System.out.println("错误：" + e.getMessage() + "，请重新输入，输入'exit'退出");
            check();
        }
    }
}
