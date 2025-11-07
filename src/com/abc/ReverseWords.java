package com.abc;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseWords {
    public static void main(String[] args) {
        String input = "hello santosh good evening";
        List<String> words = Arrays.asList(input.split(" "));
        Collections.reverse(words);
        String output = String.join(" ", words);
        System.out.println(output);

        //reverse each word individually
        String outputs[] = input.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String result : outputs) {
            String word = new StringBuilder(result).reverse().toString();
            sb.append(word).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
