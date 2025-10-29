package com.codegnan.arrays;

import java.util.Scanner;

public class readprint2DArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner scanner = new Scanner(System.in);

		        // Read number of rows and columns
		        System.out.print("Enter number of rows: ");
		        int rows = scanner.nextInt();

		        System.out.print("Enter number of columns: ");
		        int cols = scanner.nextInt();

		        // Declare a 2D array
		        int[][] array = new int[rows][cols];

		        // Read array elements
		        System.out.println("Enter elements of the array:");
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                array[i][j] = scanner.nextInt();
		            }
		        }

		        // Print the array
		        System.out.println("\nThe 2D array is:");
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                System.out.print(array[i][j] + " ");
		            }
		            System.out.println(); // move to next line after each row
		        }

		        scanner.close();
		    }
	}

