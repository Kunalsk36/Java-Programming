package org.package1;

import java.util.Scanner;

public class PrimeNumber {
	public static void main(String[] args) {	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number : ");
		int num = sc.nextInt();
		if(isPrime(num)) System.out.println("The number "+num+" is Prime Number");
		else System.out.println("The number "+num+" is Not a Prime Number");
		sc.close();
	}
	
	public static boolean isPrime(int num) {
		if(num <= 1) return false;
		if(num == 2) return true;
		if(num % 2 == 0) return false;
		for(int i = 3; i <= num/2; i+=2) {
			if(num % i == 0) return false;
		}
		return true;
	}
}
