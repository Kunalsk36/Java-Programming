package org.package1;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		
		int num1 = 0;
		int num2 = 1;
		
		for(int i = 1; i<= num; i++) {
			System.out.println(num1);
			int temp = num1;
			num1 = num2;
			num2 = num2+temp;
		}
	}

}
