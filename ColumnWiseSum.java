package com.codegnan.arrays;

import java.util.Scanner;

public class ColumnWiseSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        // Input number of rows and columns
		        System.out.print("Enter number of rows: ");
		        int rows = sc.nextInt();
		        System.out.print("Enter number of columns: ");
		        int cols = sc.nextInt();

		        int[][] arr = new int[rows][cols];

		        // Input elements of the array
		        System.out.println("Enter the elements of the array:");
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                arr[i][j] = sc.nextInt();
		            }
		        }

		        // Calculate and print column-wise sum
		        System.out.println("\nColumn-wise sum:");
		        for (int j = 0; j < cols; j++) {
		            int sum = 0;
		            for (int i = 0; i < rows; i++) {
		                sum += arr[i][j];
		            }
		            System.out.println("Sum of column " + (j + 1) + " = " + sum);
		        }

		        sc.close();
		    }

}
