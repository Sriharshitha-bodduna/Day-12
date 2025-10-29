package com.codegnan.arrays;

import java.util.Scanner;

public class MatrixProduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        // Input matrix size
		        System.out.print("Enter number of rows: ");
		        int rows = sc.nextInt();
		        System.out.print("Enter number of columns: ");
		        int cols = sc.nextInt();

		        int[][] matrix = new int[rows][cols];

		        // Input matrix elements
		        System.out.println("Enter matrix elements:");
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                matrix[i][j] = sc.nextInt();
		            }
		        }

		        // Row-wise product
		        System.out.println("\nRow-wise product:");
		        for (int i = 0; i < rows; i++) {
		            int product = 1;
		            for (int j = 0; j < cols; j++) {
		                product *= matrix[i][j];
		            }
		            System.out.println("Product of row " + (i + 1) + " = " + product);
		        }

		        // Column-wise product
		        System.out.println("\nColumn-wise product:");
		        for (int j = 0; j < cols; j++) {
		            int product = 1;
		            for (int i = 0; i < rows; i++) {
		                product *= matrix[i][j];
		            }
		            System.out.println("Product of column " + (j + 1) + " = " + product);
		        }

		        sc.close();
		    }

}
