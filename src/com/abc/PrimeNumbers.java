package com.abc;

public class PrimeNumbers {
    public static void main(String[] args) {
        int number = 13;
        boolean isPrime = true;
        for (int i = 2; i < number / 2; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }
        if (isPrime) {
            System.out.println("Prime");
        } else {
            System.out.println("Non prime");
        }
    }
}
