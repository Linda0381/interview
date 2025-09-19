package com.example.interview.tuling;


/**
 * @Author: 史小创
 * @Time: 2024/8/10 上午9:32
 * @Description: 反射的简单使用
 */

public class ReflectDemo {
    public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException {
        // 1. 获取Class对象
        Class<Student> c1 = Student.class;
        // 2. 创建对象
        Student student = new Student();
        // 3. 通过对象名.getclass方法获
        Class c2 = student.getClass();
        // 判断两者是不是同一个对象
        System.out.println(c1 == c2);

        // 通过class类静态方法获得：
        Class<?> c3 = Class.forName("com.example.interview.tuling.Student");
        System.out.println(c1 == c3);
        System.out.println(c2 == c3);

        System.out.println(c1.getSimpleName());
        System.out.println(c1.getName());
        System.out.println((Student)c1.newInstance());
        System.out.println("---------------------------");

        System.out.println(c1.getConstructors());
        System.out.println(c1.getDeclaredConstructors());
        System.out.println(c1.getFields());
    }
}

