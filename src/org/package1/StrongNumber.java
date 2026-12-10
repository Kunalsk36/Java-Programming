package org.package1;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		if(isStrongNumber(num)) System.out.println("The number "+num+" is Strong number");
		else System.out.println("The number "+num+" is not Strong number");
		sc.close();
	}
	
	public static boolean isStrongNumber(int num) {
		int temp = num;
		int sum = 0;
		while(temp != 0) {
			int digit = temp % 10;
			sum += factorial(digit);
			temp /= 10;
		}
		return num == sum;
	}
	
	public static int factorial(int num) {
		if(num == 0 || num == 1) return 1;
		int fact = 1;
		for(int i = num; i >= 1; i--) {
			fact *= i;
		}
		return fact;
	}

}
