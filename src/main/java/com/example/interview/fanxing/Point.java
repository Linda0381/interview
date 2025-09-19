package com.example.interview.fanxing;

import lombok.Data;

@Data
public class Point<A, B, C, D> {
    private A province;
    private B city;
    private C locationX;
    private C locationY;
    private D phone;


}
