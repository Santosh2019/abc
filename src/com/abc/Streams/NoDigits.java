package com.abc.Streams;

import java.util.Arrays;
import java.util.List;

public class NoDigits {
    public static void main(String[] args) {

        List<String> list = Arrays.asList("apple", "123", "pineapple123", "45565", "blueberry", "try");

        list.stream().filter(num -> !num.matches(".*[0-9].*"))
                .forEach(System.out::println);


    }
}
