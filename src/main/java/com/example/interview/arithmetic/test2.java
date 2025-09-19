package com.example.interview.arithmetic;

import java.util.Scanner;

public class test2 {
        public static void main(String[] args) {
            int k;
            String str;
            Scanner input = new Scanner(System.in);
            System.out.println("k:");
            k = input.nextInt();
            input.nextLine();
            System.out.println("str:");
            str = input.nextLine();
            StringBuilder empty = new StringBuilder(str);
            System.out.println("empty:"+empty.toString());
            //除第一个字符串外，每k个字符串使用'-'分割,flag用于记录第一个‘-’,jiShu用于记录总共几个字符
            boolean flag = false;
            int jiShu = 0;
            for (int i = 0; i < empty.length(); i++) {

                if (!flag && empty.charAt(i) != '-'){
                    jiShu ++;
                    if (jiShu >= k){
                        empty.insert(i + 1, '-');
                        System.out.println("before i="+i);
                        System.out.println("empty"+i+"="+empty);
                        System.out.println("jiShu"+i+"="+jiShu);
                        jiShu = 0;
                        i += 1;
                        System.out.println("after i="+i);
                    }
                }else if (!flag && empty.charAt(i) == '-' && jiShu < k){
                    empty.deleteCharAt(i);
                    i -= 1;
                }
                if (flag && empty.charAt(i) == '-'){
                    flag = true;
                }
            }
            //分割完后如果最后字符串满足k个字符则结尾必有‘-’，此时判断最后一个是否是‘-’，若是则删除
            if (empty.charAt(empty.length() -1) == '-'){
                empty.deleteCharAt(empty.length() -1);
            }

            //处理字母大小写
            int xiaoXie = 0;
            int daXie = 0;
            int zhiZhen = 0;
            for (int i = 0; i < empty.length(); i++) {
                if (empty.charAt(i) >= 'a' && empty.charAt(i) <= 'z'){
                    xiaoXie++;
                }
                if (empty.charAt(i) >= 'A' && empty.charAt(i) <= 'Z'){
                    daXie++;
                }
                if (i == empty.length() - 1){
                    if (xiaoXie > daXie){
                        for (int j = zhiZhen; j < i; j++) {
                            if (empty.charAt(j) >= 'A' && empty.charAt(j) <= 'Z'){
                                empty.setCharAt(j,(char) (empty.charAt(j) + 32));
                            }
                        }
                    }else if (xiaoXie < daXie){
                        for (int j = zhiZhen; j < i; j++) {
                            if (empty.charAt(j) >= 'a' && empty.charAt(j) <= 'z'){
                                empty.setCharAt(j,(char) (empty.charAt(j) - 32));
                            }
                        }
                    }
                }
                if (empty.charAt(i) == '-'){
                    if (xiaoXie > daXie){
                        for (int j = zhiZhen; j < i; j++) {
                            if (empty.charAt(j) >= 'A' && empty.charAt(j) <= 'Z'){
                                empty.setCharAt(j,(char) (empty.charAt(j) + 32));
                            }
                        }
                        daXie = 0;
                        xiaoXie = 0;
                        zhiZhen = i + 1;
                    }else if (xiaoXie < daXie){
                        for (int j = zhiZhen; j < i; j++) {
                            if (empty.charAt(j) >= 'a' && empty.charAt(j) <= 'z'){
                                empty.setCharAt(j,(char) (empty.charAt(j) - 32));
                            }
                        }
                        daXie = 0;
                        xiaoXie = 0;
                        zhiZhen = i + 1;
                    }else {
                        daXie = 0;
                        xiaoXie = 0;
                        zhiZhen = i + 1;
                    }
                }
            }
            str = empty.toString();
            System.out.println("result:"+str);
        }
}
