package com.abc;

class SingleTonLazyDemo {
    private static SingleTonLazyDemo instance = null;

    private SingleTonLazyDemo() {
        System.out.println("Hello");
    }

    public static SingleTonLazyDemo getInstance() {
        if (instance == null) {
            instance = new SingleTonLazyDemo();
        }
        return instance;
    }

    @Override
    public String toString() {
        return "SingleTonLazyDemo{}";
    }
}

public class SingleTonLazy {
    public static void main(String[] args) {
        SingleTonLazyDemo instance = SingleTonLazyDemo.getInstance();
        System.out.println(instance.toString());
    }
}
