package org.package1;

import java.util.Scanner;

public class SummationOfSmallerAndLargestPrimeNumberInRange {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the start number : ");
		int start = sc.nextInt();
		System.out.println("Enter the end number : ");
		int end = sc.nextInt();
		
		int smallestPrime = 0;
		int largestPrime = 0;
		
		for(int i = start; i <= end; i++) {
			if(isPrime(i)) {
				smallestPrime = i;
				break;
			}
		}
		
		for(int i = end; i>=start; i--) {
			if(isPrime(i)) {
				largestPrime = i;
				break;
			}
		}
		
		int sum = smallestPrime + largestPrime;
		
		System.out.println("The summation of the smallest prime number ("+smallestPrime+") + largest prime number ("+largestPrime+") is "+sum);
	}

	public static boolean isPrime(int num) {
		if(num <= 1) return false;
		if(num == 2) return true;
		if(num % 2 == 0) return false;
		for(int i = 3; i<= num/2; i+=2) {
			if(num % i == 0) return false;
		}
		return true;
	}
}
