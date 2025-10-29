package com.codegnan.arrays;

import java.util.Scanner;

public class Sumof2DArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner scanner = new Scanner(System.in);

		        // Read number of rows and columns
		        System.out.print("Enter number of rows: ");
		        int rows = scanner.nextInt();

		        System.out.print("Enter number of columns: ");
		        int cols = scanner.nextInt();

		        int[][] array = new int[rows][cols];
		        int sum = 0;

		        // Read array elements
		        System.out.println("Enter elements of the array:");
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                array[i][j] = scanner.nextInt();
		                sum += array[i][j];  // Add each element to the sum
		            }
		        }

		        // Print the sum
		        System.out.println("\nSum of all elements in the 2D array = " + sum);

		        scanner.close();
		    }

}
