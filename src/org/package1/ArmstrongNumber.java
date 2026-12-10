package org.package1;

import java.util.Scanner;

// 153 => 

public class ArmstrongNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		if(isArmStrongNumber(num)) System.out.println("Armstrong number");
		else System.out.println("Not Amstrong number");
		sc.close();
	}
	
	public static boolean isArmStrongNumber(int num) {
		if(num < 0) return false;
		int temp = num;
		int count = countDigits(num);
		int sum = 0;
		while(temp != 0) {
			int digit = temp % 10;
			sum += calcPower(digit, count);
			temp /= 10;
		}
		return num == sum;
	}
	
	public static int countDigits(int num) {
		int count = 0;
		while(num != 0) {
			count++;
			num/=10;
		}
		return count;
	}
	
	public static int calcPower(int base, int exp) {
		int power = 1;
		for(int i = 1; i <= exp; i++) {
			power *= base;
		}
		return power;
	}

}
