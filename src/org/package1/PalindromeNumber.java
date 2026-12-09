package org.package1;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		if(isPalindrome(num)) System.out.println("The number "+num+" is Palindrome");
		else System.out.println("The number "+num+" is not a Palindrome");
		sc.close();
	}

	public static boolean isPalindrome(int num) {
		int temp = num;
		int rev = 0;
		while(temp != 0) {
			int digit = temp % 10;
			rev = rev * 10 + digit;
			temp /= 10;
		}
		return num == rev;
	}
}
