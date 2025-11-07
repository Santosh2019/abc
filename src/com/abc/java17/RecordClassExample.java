package com.abc.java17;

//its immutable class using java 17 record features
record Person(String fName, int age) {
}

public class RecordClassExample {
    public static void main(String[] args) {
        Person person = new Person("Santosh", 1);
        System.out.println(person.fName() + " : " + person.age());
    }
}
