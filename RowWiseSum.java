package com.codegnan.arrays;

import java.util.Scanner;

public class RowWiseSum {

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

		        // Calculate and print row-wise sum
		        System.out.println("\nRow-wise sum:");
		        for (int i = 0; i < rows; i++) {
		            int sum = 0;
		            for (int j = 0; j < cols; j++) {
		                sum += arr[i][j];
		            }
		            System.out.println("Sum of row " + (i + 1) + " = " + sum);
		        }

		        sc.close();
		    }

}
