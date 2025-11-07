package com.abc;

class EachWordIndividuallyReverse {
    public static void main(String[] args) {
        String givenString = "Hello I am santosh";
        String format[] = givenString.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String word : format) {
            String result = new StringBuilder(word).reverse().toString();
            sb.append(result).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
