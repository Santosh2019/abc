package com.abc.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<String> greetings = CompletableFuture.supplyAsync(() -> {
            return "Hello";
        });
        System.out.println(greetings.get());
    }
}
