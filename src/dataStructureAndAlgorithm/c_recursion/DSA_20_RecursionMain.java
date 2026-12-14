package dataStructureAndAlgorithm.c_recursion;

import java.util.Arrays;
import java.util.Scanner;

public class DSA_20_RecursionMain {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter array elements: ");
        for (int i = 0; i < size; i++) {
            System.out.print(i+1 + ". ");
            arr[i] = scanner.nextInt();
        }

        System.out.println("Original Array: " + Arrays.toString(arr));

///        Call DSA_21 - Reverse Array Using Recursion
        DSA_21_ReverseArray dsa21 = new DSA_21_ReverseArray();
        dsa21.reverseArray(arr);

        System.out.println("Reversed Array: " + Arrays.toString(arr));

///        DSA - 22 : Sum of N Numbers Using Parameterized Recursion
        System.out.print("Enter value on N : ");
        int n1 = scanner.nextInt();

        DSA_22_NumberSumUsingParameterizedRecursion dsa22 = new DSA_22_NumberSumUsingParameterizedRecursion();

        System.out.println("Sum of first " + n1 + " numbers using parameterised recursion : " + dsa22.recursiveSum(n1));

///        DSA - 23 : Sum using Functional Recursion
        System.out.print("Enter value of N : ");
        int n2 = scanner.nextInt();

        DSA_23_NumberSumUsingFunctionalRecursion dsa23 = new DSA_23_NumberSumUsingFunctionalRecursion();

        System.out.println("Sum of first " + n2 + " numbers using functional recursion : " + dsa23.recursiveSum(n2));

///        DSA - 24 : Sum Of Array Using Recursion
        int[] arr2 = {10, 20, 30, 40, 50};

        DSA_24_SumOfArrayElement dsa24 = new DSA_24_SumOfArrayElement();

        System.out.println("Array Sum : " + dsa24.arraySum(arr2));

///        DSA - 25 : Nth Fibonacci Number using Recursion
        System.out.print("Enter a value of N : ");
        int n = scanner.nextInt();

        System.out.println("Nth Fibonacci Number : " +
                DSA_25_NthFibonacciUsingRecursion.nthFibonacci(n));
        scanner.close();
    }
}