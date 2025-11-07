package com.abc.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupOfAnagram {
    public static void main(String[] args) {
        String str[] = {"god", "dog", "abc", "bca", "cat"};
        List<String> result = Arrays.stream(str).collect(Collectors.toList());
        Map<String, List<String>> stringListMap = result
                .stream()
                .collect(Collectors.groupingBy(word -> {
                    char[] charArray = word.toCharArray();
                    Arrays.sort(charArray);
                    return new String(charArray);
                }));
        stringListMap.entrySet()
                .stream()
                .map(Map.Entry::getKey)
                .collect(Collectors.toList())
                .forEach(System.out::println);
    }
}
