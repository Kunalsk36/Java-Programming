package org.package1;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		System.out.println("The reverse number of number "+num+" is "+reverseNum(num));
		sc.close();
	}

	public static int reverseNum(int num) {
		int rev = 0;
		while(num != 0) {
			int digit = num % 10;
			rev = rev * 10 + digit;
			num /= 10;
		}
		return rev;
	}
}
