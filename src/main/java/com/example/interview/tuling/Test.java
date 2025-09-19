package com.example.interview.tuling;

public class Test {
    private String name;
    StringBuffer buffer = new StringBuffer();
    StringBuilder builder = new StringBuilder();
    public static void main(String[] args) {
        Test t = new Test();
        t.test(10);
        OutClass outClass = new OutClass();
        outClass.outPrint(20);

    }

    //局部final变量a,b
    public void test(final int b) {//jdk8在这里做了优化, 不用写,语法糖，但实际上也是有的，也不能修改
        final int a = 10;
        //匿名内部类
        new Thread() {
            public void run() {
                System.out.println(a);
                System.out.println(b);
            }
            ;
        }.start();
    }
}
    class OutClass {
        private int age = 12;
        public void outPrint(final int x) {
            class InClass {
                public void InPrint() {
                    System.out.println(x);
                    System.out.println(age);
                }
            }
            new InClass().InPrint();
        }
}
