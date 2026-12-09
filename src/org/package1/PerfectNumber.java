package org.package1;

import java.util.Scanner;

// 6 is example of perfect number 
// factors of 6 are - 1, 2, 3, 6 
// 1+2+3 = 6 == 6 (sum of fadctors of number except that number should be equal to number).

// 8 - not a perfect number
// factors of 8 are - 1, 2, 4, 8
// 1+2+4 = 7 != 8 

public class PerfectNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		if(isPerfectNumber(num)) System.out.println("The number "+num+" is a Perfect number");
		else System.out.println("The number "+num+" is not a Perfect number");
	}
	
	public static boolean isPerfectNumber(int num) {
		int sum = 0;
		for(int i = 1; i <= num/2; i++) {
			if(num % i == 0) {
				sum += i;
			}
		}
		return num == sum;
	}

}
