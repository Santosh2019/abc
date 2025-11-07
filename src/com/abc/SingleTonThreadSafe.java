package com.abc;
class SingleTonThreadSaf {
    private static SingleTonThreadSaf instance = null;

    private SingleTonThreadSaf() {
    }

    public static SingleTonThreadSaf getInstance() {
        synchronized (SingleTonThreadSaf.class) {
            if (instance == null) {
                instance = new SingleTonThreadSaf();
            }
        }
        return instance;
    }
}

public class SingleTonThreadSafe {

    public static void main(String[] args) {

    }
}
