package ru.otus.java.basic.homeworks.homework2;

import java.util.Arrays;

public class homework2 {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 8, 7, 9};
        int[] arr2 = {3, 7, 5, 4, 7, 2};
        printingAString(5, "Второе домашнее задание");
        sumAndPrint(arr);
        fillingAnArray(arr, 5);
        incrementsEachElement(arr2, 7);
        arrayComparison(arr);
    }

    public static void printingAString(int a, String S1) {
        for (int i = 0; i < a; i++) {
            System.out.println(S1);
        }
    }


    public static void sumAndPrint(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 5) {
                sum += arr[i];
            }
        }
        System.out.println(sum);
    }

    public static void fillingAnArray(int[] arr, int value) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = value;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void incrementsEachElement(int[] arr2, int value) {
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] += value;
        }
        System.out.println(Arrays.toString(arr2));
    }

    public static void arrayComparison(int[] arr) {
        int leftSum = 0;
        int rightSum = 0;
        int amountGreater = 0;
        for (int i = 0; i < arr.length / 2; i++) {
            leftSum += arr[i];
        }
        for (int i = arr.length / 2; i < arr.length; i++) {
            rightSum += arr[i];
        }
        if (leftSum > rightSum) {
            amountGreater = leftSum;
        } else amountGreater = rightSum;
        System.out.println(amountGreater);
    }
}
