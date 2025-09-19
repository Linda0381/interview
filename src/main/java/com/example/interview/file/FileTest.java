package com.example.interview.file;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class FileTest {
    public static void main(String[] args) {
        try {
            test3();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void test1() {
        try {
            File file = new File("/Users/mac/Downloads/专科-教育部学籍在线验证报告_贺灵.pdf");
            File f2 = new File("/Users/mac/", "Downloads/本科-教育部学籍在线验证报告_贺灵.pdf");
            //file.createNewFile();
            System.out.println("file is exists:"+file.exists());
            file.delete();
            System.out.println("f2 is exists-1:"+f2.exists());
            f2.delete();
            System.out.println("f2 is exists-2:"+f2.exists());
            //file.createNewFile();
            System.out.println("file name:"+file.getName());
            //f2.createNewFile();
            System.out.println("f2 name:"+f2.getName());
            System.out.println("file parent file:"+file.getParentFile());
            System.out.println("file length:"+file.length());
            //file.mkdirs();
            File f3 = new File("/Users/mac/Downloads/专科-教育部学历证书电子注册备案表_贺灵.pdf");

            System.out.println("f3 is file:"+f3.isFile());
            System.out.println("f3 is directory:"+f3.isDirectory());
            System.out.println("f3 lasted modify time:"+f3.lastModified());
            File f4 = new File("/Users/mac/Downloads");
            File[] data = f4.listFiles();
            System.out.println("f4 length："+data.length);
            for (int i=0; i<data.length; i++){
                System.out.println("f4 list:"+data[i]);
            }
            System.out.println("----------------------------------------------------------------");
            String[] paths = f4.list();
            System.out.println("paths length："+paths.length);
            for (int i=0; i<paths.length; i++){
                System.out.println("paths list:"+paths[i]);
            }

        }catch (Exception e){
            System.out.println("error:"+e.getMessage());
        }

    }

    public static void test2() throws Exception{
        File file= new File("/Users/mac/Downloads/hello.pdf");
        File file2= new File("/Users/mac/Downloads/hello2.pdf");
        if(file.exists()){
            file.delete();
        }else {
            file.createNewFile();
        }
    }

    public static void test3() throws IOException {
        File file= new File("/Users/mac/Downloads/test/test.txt");
        if(!file.getParentFile().exists()){
            file.getParentFile().mkdirs();
            file.createNewFile();
        }
    }
}
