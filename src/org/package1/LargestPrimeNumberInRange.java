package org.package1;

import java.util.Scanner;

public class LargestPrimeNumberInRange {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Etner the start number : ");
		int start = sc.nextInt();
		System.out.println("Enter the end number : ");
		int end = sc.nextInt();
		sc.close();
		if(end < start) {
			System.out.println("Invalid Input");
			return;
		}
		
		for(int i = end; i >= start; i--) {
			if(isPrime(i)) {
				System.out.println("The largest prime number in a given range is " + i);
				break;
			}
		}
		
	}

	public static boolean isPrime(int num) {
		if (num <= 1) return false;
		if (num == 2) return true;
		if (num % 2 == 0) return false;
		for(int i = 3; i <= num/2; i++) {
			if(num % 2 == 0) return false;
		}
		return true;
	}
}
