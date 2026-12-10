package org.package1;

import java.util.Scanner;

public class BinaryToDecimal {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num = sc.nextInt();
		int dec = 0;
		int position = 1;
		while(num != 0) {
			int rem = num % 10;
			dec = dec + position * rem;
			position *= 2;
			num /= 10;
		}
		System.out.println(dec);
		sc.close();
	}
}
