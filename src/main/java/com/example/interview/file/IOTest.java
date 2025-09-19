package com.example.interview.file;

import lombok.extern.slf4j.Slf4j;

import java.io.*;

@Slf4j
public class IOTest {
    public static void main(String[] args) {
        try {
            IOTest ioTest = new IOTest();
            //ioTest.test8();
            //ioTest.test9();
            ioTest.test12();
        }catch (Exception e){
            //log.error("error:", e);

        }
    }

    public void outputStreamTest() throws Exception{
        File file = new File("/Users/mac/Downloads/test/hello.text");
        if(!file.exists()){
            file.getParentFile().mkdirs();

        }
        OutputStream outputStream = new FileOutputStream(file, true);
        String str = "hello world";
        String str3 = "世界你好hhhbbfdghbvb";
        byte[] bytes = str3.getBytes();
        outputStream.write(bytes, 3, 9);
        System.out.println("内容长度："+bytes.length+ ", 输出内容："+str);
        outputStream.close();


    }

    public static void InputStreamTest() throws Exception{
        File file = new File("/Users/mac/Downloads/test/hello.text");
        InputStream in = new FileInputStream(file);
        byte[] bytes = new byte[1024];
        int result = in.read(bytes);
        System.out.println("读取数据："+new String(bytes, 0, result));
        int result2 = in.read(bytes);
        System.out.println("result2:"+result2);
        in.close();
    }

    public static void test3() throws Exception{
        File file = new File("/Users/mac/Downloads/test/hello.text");
        if(file.exists()){
            InputStream in = new FileInputStream(file);
            byte[] data = new byte[1024];
            int foot = 0;
            int temp = 0;
            //temp = in.read();
            while ((temp = in.read()) != -1){
                data[foot ++] = (byte) temp;
                System.out.println("data[foot]:"+foot);
            }
            in.close();
            System.out.println("循环读取数据："+new String(data, 0, foot));
        }
    }

    public static void writerTest() throws Exception{
        File file = new File("/Users/mac/Downloads/test/hello2.text");
        Writer writer = new FileWriter(file, true);
        String str = "hello world !";
        writer.write(str);
        String str2 = "have money immediately";
        char[] data = str2.toCharArray();
        writer.write(data);
        String str3 = "have a lot money tomorrow";
        writer.append(str3);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("have money").append("every day");
        writer.append(stringBuffer);
        StringBuilder builder = new StringBuilder();
        builder.append("a lot of money").append("every month");
        writer.append(builder);
        writer.close();
    }

    public static void readerTest() throws Exception{
        File file = new File("/Users/mac/Downloads/test/hello2.text");
        if(file.exists()){
            Reader reader = new FileReader(file);
            char[] data = new char[1024];
            int len = reader.read(data);
            System.out.println("data:"+new String(data, 0, len));
            reader.close();
        }

    }

    public static void test6() throws Exception{
        File file = new File("/Users/mac/Downloads/test/hello3.txt");
        if(!file.exists()){
            file.getParentFile().mkdirs();
        }
        Writer writer = new FileWriter(file);
        String str = "hello world !";
        writer.write(str);
        writer.flush();
    }

    public static void test8() throws Exception{
        File file = new File("/Users/mac/Downloads/test/hello3.txt");
        InputStream input = new FileInputStream(file);
        Reader reader = new InputStreamReader(input);
        char[] data = new char[1024];
        int len = reader.read(data);
        reader.close();
        input.close();
        System.out.println("字节流转换为字符输入流："+new String(data, 0, len));
    }

    public static void test9() throws Exception{
        File file = new File("/Users/mac/Downloads/test2/hello4.txt");
        if (!file.exists()){
            file.getParentFile().mkdirs();
        }
        OutputStream output = new FileOutputStream(file);
        Writer writer = new OutputStreamWriter(output);
        String str = "a plenty money";
        writer.write(str);
        writer.flush();
        writer.close();

        System.out.println("字节输出流转换为字符输出流");
    }

    public static void test10() throws Exception{
        File file = new File("/Users/mac/Downloads/test2/hello4.txt");
        Writer writer = new FileWriter(file);
        Reader reader = new FileReader(file);
        OutputStream out = new FileOutputStream(file);
        InputStream input = new FileInputStream(file);
    }

    public static void test11() throws Exception{
        File infile = new File("/Users/mac/Downloads/test2/hello4.txt");
        InputStream input = new FileInputStream(infile);
        byte[] data = new byte[1024];
        int len = 0;
        File file = new File("/Users/mac/Downloads/test2/hello5.txt");
        if(!file.getParentFile().exists()){
            file.getParentFile().mkdirs();
        }
        OutputStream output = new FileOutputStream(file);
        while ((len = input.read(data)) != -1){
            output.write(data, 0, len);
        }
        input.close();
        output.close();
    }

    public static void test12() throws Exception{
        System.getProperties().list(System.out);
    }

    public static void test13() throws Exception{

    }

    public static void test14() throws Exception{

    }

    public static void test15() throws Exception{

    }

    public static void test999() throws Exception{

    }
}
