package org.package1;

import java.util.Scanner;

public class SmallestPrimeNumberInRange {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the start number: ");
		int start = sc.nextInt();
		System.out.println("Enter the end number : ");
		int end = sc.nextInt();
		for(int i = start; i <= end; i++) {
			if(isPrime(i)) {
				System.out.println("The smallest Prime number within given range is "+i);
				break;
			}
		}
	}

	public static boolean isPrime(int num) {
		if (num <= 1) return false;
		if (num == 2) return true;
		if (num % 2 == 0) return false;
		for(int i = 3; i <= num/2; i++) {
			if(num % i == 0) return false;
		}
		return true;
	}
}
