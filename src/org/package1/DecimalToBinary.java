package org.package1;

import java.util.Scanner;

public class DecimalToBinary {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		int binary = 0;
		int position = 1;
		while (num != 0) {
			int rem = num % 2;
			binary = binary + position * rem;
			position = position * 10;
			num /= 2;
		}
		System.out.println(binary);
		sc.close();
	}
}