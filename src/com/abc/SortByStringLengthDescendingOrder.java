package com.abc;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortByStringLengthDescendingOrder {
    public static void main(String[] args) {
        String str = "i am the best programmer in this world";
        List<String> stringList = Arrays.asList(str.split(" "));
        String s1 = stringList.stream()
                .sorted(Comparator.comparing(String::length)
                        .reversed())
                .collect(Collectors.joining(" "));

        System.out.println(s1);
    }
}
