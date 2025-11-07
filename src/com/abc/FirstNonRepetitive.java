package com.abc;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

class FirstNonRepetitive {
    public static void main(String[] args) {
        String str = "javaa";
        List<Character> collect = str.chars().mapToObj(ch -> (char) ch).collect(Collectors.toList());
        Map<Character, Long> result = collect.stream()
                .collect(Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new, Collectors.counting()));
        Character character = result.entrySet()
                .stream().filter(num -> num.getValue() == 1).
                        map(Map.Entry::getKey).findFirst().get();
        System.out.println(character);
    }
}
