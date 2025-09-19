package com.example.interview.basic;

public class LambdaExpression {
    public static void main(String[] args) {
        //fun(() -> System.out.println("hello world !"));
        /*fun((x, y) -> {
            System.out.println("come money");
            System.out.println("have money");
            System.out.println(x+y);
            return x+y;
        });*/
        //fun2(str -> System.out.println(str));
        fun((int ... param) -> IMessage.sum(param));
    }

    public static void fun(IMessage msg){
        //msg.print();
        System.out.println(msg.add(10, 20, 30));
    }

    public static void fun2(IMessage msg){
        //msg.print();
        //msg.test("have a lot of money !");
    }


}
