package org.arrayprogram;

import java.util.Arrays;

public class DuplicateArray {
	public static void main(String[] args) {
		int[] arr = {2,7,5,2,5,3, 2};
		int[] res = new int[duplicate(arr)];
		int k = 0;
		for(int i = 0; i < arr.length; i++) {
			int count = 0;
			for(int j = i+1; j < arr.length; j++) {
				if(arr[i] == arr[j]) {
					count++;
				}
			}
			if(count == 0) {
				res[k++] = arr[i];
			}
		}
		
		System.out.println(Arrays.toString(res));
	
	}
	
	public static int duplicate(int[] arr) {
		int duplicateRemovedC = arr.length;
		for(int i = 0; i < arr.length; i++) {
			for(int j = i+1; j < arr.length; j++) {
				if(arr[i] == arr[j]) {
					duplicateRemovedC--;
					break;
				}
			}
		}
		return duplicateRemovedC;
	}
}
