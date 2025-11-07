package com.abc;

public class WordReversalProgram {
    public static void main(String[] args) {
/*
        Input = Java Stream API are Great
        Output =avaJ maertS IPA era taerG
*/
        String input = "Java Stream API are Great";
        String[] strings = input.split(" ");
        StringBuilder builder = new StringBuilder();
        for (String word : strings) {
            String reverse = new StringBuilder(word).reverse().toString();
            builder.append(reverse).append(" ");
        }

        System.out.println(builder.toString());
    }
}
