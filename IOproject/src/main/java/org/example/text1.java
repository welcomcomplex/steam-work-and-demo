package org.example;

import javax.print.DocFlavor;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class text1 {
    public static void main(String[] args) throws IOException {
        String str = "https://wenku.baidu.com/view/4486507c80c4bb4cf7ec4afe04a1b0717fd5b329.html?_wkts_=1766316705059";
        String str1 = "https://www.meimeiming.com/zhouyi/5143.html";
        String result = weCrawler(str);
        String result1 = weCrawler(str1);
        ArrayList<String> arr = gettrue(result,"(.{1})(、)",1);
        ArrayList<String> brr = gettrue(result1,"(、)(.{2})",2);
        HashSet<String> hash = getname(arr,brr,30,40);
    }

    private static HashSet<String> getname(ArrayList<String> arr, ArrayList<String> brr, int i, int i1) {
        HashSet<String> hsboy = new HashSet<>();
        while(true){
            if(hsboy.size() == i){
                break;
            }
            Collections.shuffle(arr);
            Collections.shuffle(brr);
            hsboy.add(arr.get(0) + brr.get(0));
        }
        HashSet<String> hsgirl = new HashSet<>();
        while(true){
            if(hsgirl.size() == i){
                break;
            }
            Collections.shuffle(arr);
            Collections.shuffle(brr);
            hsgirl.add(arr.get(0) + brr.get(0));
        }
        HashSet<String> result = new HashSet<>();
        Random r= new Random();

        for (String s : hsboy) {
            result.add(s + "-男-" +(r.nextInt(10)+8));
        }
        for (String string : hsgirl) {
            result.add(string + "-女-" + (r.nextInt(12)+9));
        }
        return result;
    }

    private static ArrayList<String> gettrue(String result, String args, int i) {
        Pattern pa = Pattern.compile(args);
        Matcher matcher = pa.matcher(result);
        ArrayList<String> arr = new ArrayList<>();
        while(matcher.find() ){
            arr.add(matcher.group(i));
        }
        return arr;
    }

    private static String weCrawler(String str) throws IOException {
        StringBuilder st = new StringBuilder();
        URL ur = new URL(str);
        URLConnection uc = ur.openConnection();
        uc.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");


        InputStreamReader isr = new InputStreamReader(uc.getInputStream());
        BufferedReader inputStream = new BufferedReader(isr);

        //byte[] by = new byte[1024];
        String len;
        while((len = inputStream.readLine()) != null){
            st.append(len);
        }
        return st.toString();
    }
}
