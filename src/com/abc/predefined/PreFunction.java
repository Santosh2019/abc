package com.abc.predefined;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PreFunction {
    public static void main(String[] args) {

        //Function example
        //input gheto output deto
        Function<String, String> function = str -> str.toUpperCase();
        System.out.println(function.apply("abc"));

        //Predicate example
        //input gheto conditions check krto
        Predicate<String> stringPredicate = s -> s.endsWith("a");
        System.out.println(stringPredicate.test("java"));

        //Consumer example
        //input Gheto output det Nahi
        Consumer<String> consumer = s -> System.out.println("Hello " + s);
        consumer.accept("world");

        //Supplier example
        //input ghet nahi output deto
        Supplier<Double> supplier = () -> Math.random();
        System.out.println(supplier.get());

    }
}
