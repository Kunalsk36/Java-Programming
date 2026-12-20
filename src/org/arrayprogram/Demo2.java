package org.arrayprogram;

import java.util.ArrayList;
import java.util.Arrays;

public class Demo2 {

	public static void main(String[] args) {
		int[] arr = {5, 7, 6, 8, 11, 10};
		int primeCount = 0;
		for(int i = 0; i < arr.length; i++) {
			if(isPrime(arr[i])) {
				primeCount++;
			}
		}
		int[] res = new int[primeCount];
		int k = 0;
		for(int i = 0; i < arr.length; i++) {
			if(isPrime(arr[i])) {
				res[k++] = arr[i]; 
			}
		}
		System.out.println("Array : "+Arrays.toString(arr));
		System.out.println();
		System.out.println("Result : "+Arrays.toString(res));
		System.out.println("Result array length : "+res.length);
		
	}
	
	public static boolean isPrime(int num) {
		if(num <= 1) return false;
		if(num == 2) return true;
		if(num % 2 == 0) return false;
		for(int i = 3; i <= num/2; i=i+2) {
			if(num % i == 0) {
				return false;
			}
		}
		return true;
	}

}
