package com.abc.Streams;


import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByLetter {

    public static void main(String[] args) {

        String s[] = {"apple", "pineapple", "banana", "water melon", "amrud"};

        List<String> listOfString = Arrays.asList(s).stream().collect(Collectors.toList());

        Map<Character, List<String>> listMap = listOfString.stream().collect(Collectors.groupingBy(c -> c.charAt(0)));

        listMap.entrySet().forEach(System.out::println);

    }
}
