package com.abc.Streams;

import java.util.Arrays;
import java.util.List;

public class RemoveNullStrings {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", null, "", "apple", "distinct");
        list.stream().filter(num -> num != null && (!num.isEmpty()))
                .forEach(System.out::println);
    }
}
