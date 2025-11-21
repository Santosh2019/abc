package com.abc;

public class PrimeNumber {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 13};
        for (int result : arr) {
            boolean isPrime = true;
            if (result < 2) {
                isPrime = false;
            }
            for (int i = 2; i * i < result; i++) {
                if (result % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.print(" " + result);
            }
        }
    }
}
