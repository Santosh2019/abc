package com.abc.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FirstElement {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "orange", "parrot", "pineapple", "peacock", "blueberry");
        Optional<String> stringOptional = list.stream().filter(str -> str.startsWith("j")).findFirst();
        System.out.println(stringOptional);
    }
}
