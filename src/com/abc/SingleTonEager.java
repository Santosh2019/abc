package com.abc;

class DemoSingleTon {
    private static final DemoSingleTon instance = new DemoSingleTon();

    private DemoSingleTon() {
        System.out.println("Hello");
    }

    public static DemoSingleTon getInstance() {
        return instance;
    }
}

public class SingleTonEager {
    public static void main(String[] args) {
        DemoSingleTon singleTon = DemoSingleTon.getInstance();
        System.out.println(singleTon);
    }
}
