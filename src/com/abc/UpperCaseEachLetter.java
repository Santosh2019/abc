package com.abc;

import java.util.Arrays;
import java.util.stream.Collectors;

public class UpperCaseEachLetter {
    public static void main(String[] args) {

        String str = "hello i am from pune";

        String collect = Arrays.stream(str.split(" "))
                .map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))
                .collect(Collectors.joining(" "));
        System.out.println(collect);
    }
}
