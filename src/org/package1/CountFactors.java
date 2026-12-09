package org.package1;

import java.util.Scanner;

//num = 6 ==> Factors - 1, 2, 3, 6 
// so the count = 4
public class CountFactors {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		System.out.println("The count of Factors of number "+num+" is "+countFactors(num));
		sc.close();
	}

	public static int countFactors(int num) {
		int count = 0;
		for(int i = 1; i <= num; i++) {
			if(num % i == 0 ) count++;
		}
		return count;
	}
}