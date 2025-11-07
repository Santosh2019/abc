package com.abc.Streams;

import java.util.Arrays;
import java.util.List;

public class VowelsDemo {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "orange", "pineapple", "berry", "blueberry", "try");
        list.stream().
                filter(str -> str.matches(".*[aeiou].*"))
                .forEach(System.out::println);
    }
}
