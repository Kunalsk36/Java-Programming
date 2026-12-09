package org.package1;

import java.util.Scanner;

// num = 6 ==> Factors - 1, 2, 3, 6 

public class PrintFactors {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number : ");
		int num = sc.nextInt();
		System.out.println("Factors are : ");
		for(int i = 1; i <= num; i++) {
			if(num % i == 0) {
				System.out.println(i);
			}
		}
		sc.close();
	}

}
