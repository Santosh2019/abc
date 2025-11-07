package com.abc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MoveZeros {
    public static void main(String[] args) {
        int array[] = {1, 2, 0, 4, 0, 5, 6};
        List<Integer> integerList = Arrays.stream(array).mapToObj(c -> (int) c).collect(Collectors.toList());
        List<Integer> integerList1 = integerList.stream().filter(number -> number == 0).collect(Collectors.toList());
        List<Integer> integerList2 = integerList.stream().filter(number -> number >= 1).collect(Collectors.toList());
        List<Integer> list = new ArrayList<>();
        list.addAll(integerList1);
        list.addAll(integerList2);
        System.out.println(list);

        //with concise the code;
        List<Integer> result = Stream.concat(
                Arrays.stream(array).filter(num -> num == 0).boxed(),
                Arrays.stream(array).filter(num -> num == 1).boxed()
        ).collect(Collectors.toList());
        System.out.println("Result: " + result);
    }
}
