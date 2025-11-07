package com.abc;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class ReverseStringAsPerLength {
    public static void main(String[] args) {
        String str = "hello i am santosh limbale";
        String stringList = Arrays.asList(str.split(" ")).stream()
                .sorted(Comparator.comparing(String::length).reversed())
                .collect(Collectors.joining(" "));
        System.out.println(stringList);
    }
}
