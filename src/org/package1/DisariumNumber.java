package org.package1;

import java.util.Scanner;

// 145

public class DisariumNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		if(isDisariumNumber(num)) System.out.println("Disarium number");
		else System.out.println("not desarium number");
		sc.close();
	}
	
	public static boolean isDisariumNumber(int num) {
		int count = countDigits(num);
		int temp = num;
		int sum = 0;
		while(temp != 0) {
			int digit = temp % 10;
			sum += caclPower(digit, count--);
			temp /= 10;
		}
		return sum == num;
	}
	
	public static int countDigits(int num) {
		int count = 0;
		while(num != 0) {
			count++;
			num /= 10;
		}
		return count;
	}
	
	public static int caclPower(int base, int exp) {
		int power = 1;
		for(int i = 1; i <= exp; i++) {
			power *= base;
		}
		return power;
	}

}
