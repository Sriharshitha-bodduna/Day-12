package com.codegnan.arrays;

import java.util.Scanner;

public class AddTwoMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        // Input dimensions of matrices
		        System.out.print("Enter number of rows: ");
		        int rows = sc.nextInt();
		        System.out.print("Enter number of columns: ");
		        int cols = sc.nextInt();

		        int[][] a = new int[rows][cols];
		        int[][] b = new int[rows][cols];
		        int[][] sum = new int[rows][cols];

		        // Input first matrix
		        System.out.println("Enter elements of first matrix:");
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                a[i][j] = sc.nextInt();
		            }
		        }

		        // Input second matrix
		        System.out.println("Enter elements of second matrix:");
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                b[i][j] = sc.nextInt();
		            }
		        }

		        // Add the matrices
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                sum[i][j] = a[i][j] + b[i][j];
		            }
		        }

		        // Display the result
		        System.out.println("\nResultant Matrix (Sum of A and B):");
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                System.out.print(sum[i][j] + " ");
		            }
		            System.out.println();
		        }

		        sc.close();
		    }

}
