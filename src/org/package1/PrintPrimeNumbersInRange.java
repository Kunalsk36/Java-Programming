package org.package1;

import java.util.Scanner;

public class PrintPrimeNumbersInRange {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the start number for range : ");
		int start = sc.nextInt();
		System.out.println("Enter the end number for range : ");
		int end = sc.nextInt();
		
		for(int i = start; i <= end; i++) {
			if(isPrime(i)) System.out.print(i+", ");
		}
	}

	public static boolean isPrime(int num) {
		if(num <= 1) return false;
		if(num == 2) return true;
		if(num % 2 == 0) return false;
		for(int i = 3; i <= num/2; i++) {
			if(num % i == 0) return false;
		}
		return true;
	}
}
