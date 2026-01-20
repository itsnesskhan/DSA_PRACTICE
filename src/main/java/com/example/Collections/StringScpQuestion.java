package com.example.Collections;

public class StringScpQuestion {

    public static void main(String[] args) {
        String s1 = "ABC";
        String s2 = new String("ABC");
        String s3= new String("ABC");
        StringBuilder sb = new StringBuilder("ABC");

        System.out.println(s1==s2);
        System.out.println(s2==s3);
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
    }
}
