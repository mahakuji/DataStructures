package com.dsa.arrays;

import java.util.Arrays;

public class SegregateEvenAndOddNumbers {
    public static void main(String[] args) {
        int[] nums = {12, 34, 45, 9, 8, 90, 3};
        int[] arr = sortEvenOdd(nums);

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static int[] sortEvenOdd(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            while (left <= right && nums[left] % 2 == 0) {
                left++;
            }
            while (left <= right && nums[right] % 2 != 0) {
                right--;
            }
            if (left < right) {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;

                left++;
                right--;
            }

        }
        Arrays.sort(nums, 0, left);
        Arrays.sort(nums, left, nums.length);
        return nums;
    }
}

