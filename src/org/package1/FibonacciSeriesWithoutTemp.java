package org.package1;

import java.util.Scanner;

public class FibonacciSeriesWithoutTemp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		int num1 = 0;
		int num2 = 1;
		for(int i = 1; i <= num; i++) {
			System.out.println(num1);
			num2 = num1+num2;
			num1 = num2-num1;
		}
	}

}
