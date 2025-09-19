package com.example.interview.tuling;

import java.util.HashMap;
import java.util.Map;

public class HashEquals {
    public static void main(String[] args) {
        HashEquals e1 = new HashEquals();
        System.out.println(e1.hashCode());
        HashEquals e2 = new HashEquals();
        System.out.println(e2.hashCode());
        Map map = new HashMap();
        map.put("key1", "zhangsan");
        map.put("key2","lisi");
        System.out.println(map.get("key1").hashCode());
        System.out.println(map.get("key2").hashCode());
    }
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
