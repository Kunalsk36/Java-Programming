package org.package1;

import java.util.Scanner;

public class PowerOfNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the base number : ");
		int base = sc.nextInt();
		System.out.println("Enter the exp : ");
		int exp = sc.nextInt();
		
		int power = 1; 
		for(int i = 1; i <= exp; i++) {
			power *= base;
		}
		
		System.out.println(power);

	}

}
