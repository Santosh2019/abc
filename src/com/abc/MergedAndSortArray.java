package com.abc;

import java.util.Arrays;

public class MergedAndSortArray {

    public static void main(String[] args) {

        int one[] = {1, 3, 2, 4};

        int two[] = {5, 6, 7, 8};

        int merged[] = new int[one.length + two.length];

        System.arraycopy(one, 0, merged, 0, one.length);

        System.arraycopy(two, 0, merged, one.length, two.length);

        Arrays.sort(merged);

        System.out.println(Arrays.toString(merged));
    }
}
