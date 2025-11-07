package com.abc;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        String s = "shashank";
        List<Character> characterList = s.chars().mapToObj(c -> (char) c).collect(Collectors.toList());
        LinkedHashMap<Character, Long> map = characterList.stream()
                .collect(Collectors.groupingBy(Function.identity(),
                LinkedHashMap::new, Collectors.counting()));
        Character character = map.entrySet().stream().filter(num -> num.getValue() == 1).map(Map.Entry::getKey).findFirst().get();
        System.out.println(character);
    }
}
