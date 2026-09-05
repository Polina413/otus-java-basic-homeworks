package ru.otus.java.basic.homeworks;

public class Homework3 {
    static void main(String[] args) {
        int[][] arr2d = {{1, 1, -5, 1}, {-10, -1, 1, 3}, {9, 4, 1, 20}};
        char[][] arr = new char[5][5];
        System.out.println(sumOfPositiveElements(arr2d));
        printingASquare(6);
        zeroingDiagonals(arr);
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

    static void zeroingDiagonals(char[][] arr) {
        int size = 5;
        char[][] array = new char[size][size];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = '.';
            }
        }
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (i == j) {
                    array[i][j] = '0';
                }
            }
        }
        advancedPrint2DArray(array);
    }


    public static void advancedPrint2DArray(char[][] array) {
        System.out.print("* ");
        for (int i = 0; i < array[0].length; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        for (int i = 0; i < array.length; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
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


