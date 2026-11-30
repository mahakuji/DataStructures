package com.dsa.arrays;

import java.util.Arrays;

public class Average {
    public static void main(String[] args) {
        int[] arr = new int[10];
        int rollNumber = 1;

        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = rollNumber++;
        }

        System.out.println(Arrays.toString(arr));

        }
}
