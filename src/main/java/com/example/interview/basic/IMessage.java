package com.example.interview.basic;

@FunctionalInterface
public interface IMessage {
    //public void print();
    //public void test(String str);
    //public int add(int x, int y);
    public int add(int ... params);
    static int sum(int ... params){
        int sum = 0;
        for (int temp : params){
            sum += temp;
        }
        return sum;
    }

}
