package org.package1;

import java.util.Scanner;

public class AutomorphicNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		
		if(isAutomorphicNumber(num)) System.out.println("Automorphic Number");
		else System.out.println("Not automorphic number");
		sc.close();
	}
	
	public static boolean isAutomorphicNumber(int num) {
		int count = countDigits(num);
		int divisor = 1;
		for(int i = 1; i <= count; i++) {
			divisor *= 10;
		}
		return num == (num*num)%divisor;
	}
	
	public static int countDigits(int num) {
		int count = 0;
		while(num != 0) {
			count++;
			num /= 10;
		}
		return count;
	}

}
