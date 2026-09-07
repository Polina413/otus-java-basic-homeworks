package ru.otus.java.basic.homeworks;

public class Homework3 {
    static void main(String[] args) {
        int[][] arr2d = {{1, 1, -5, 1}, {-1, 2, 5, 3}, {9, 4, 1, 20}, {4, 5, 9, 1}};
        System.out.println(sumOfPositiveElements(arr2d));
        printingASquare(6);
        zeroingDiagonals(arr2d);
        System.out.println(findMax(arr2d));
        System.out.println(sumElementsSecondRow(arr2d));
    }

    static int sumOfPositiveElements(int[][] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > 0) {
                    sum += arr[i][j];
                }
            }
        }
        return sum;
    }

    static void printingASquare(int size) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print('*');
            }
            System.out.println();
        }
    }

    static void zeroingDiagonals(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (i == j) {
                    arr[i][j] = 0;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }


    static int findMax(int[][] array) {
        int maxElement = array[0][0];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > maxElement) {
                    maxElement = array[i][j];
                }
            }
        }
        return maxElement;
    }

    static int sumElementsSecondRow(int[][] array) {
        int sum = 0;
        if (array.length < 2) {
            return -1;
        }
        for (int j = 0; j < array[1].length; j++) {
            sum += array[1][j];
        }
        return sum;
    }
}