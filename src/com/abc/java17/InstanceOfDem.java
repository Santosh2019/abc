package com.abc.java17;

public class InstanceOfDem {
    public static void main(String[] args) {

        Object object = "Hello I am java 17";
        //before java 17
        if (object instanceof String) {
            String s = (String) object;
            System.out.println(s.toUpperCase());
        }

        //after java 17
        if (object instanceof String s) {
            System.out.println(s.toUpperCase());
        }

    }
}
