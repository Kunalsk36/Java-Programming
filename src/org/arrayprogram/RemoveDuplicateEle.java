package org.arrayprogram;

import java.util.Arrays;

public class RemoveDuplicateEle {

	public static void main(String[] args) {
		int[] arr = {2, 7, 5, 2, 5, 3};
		int size = arr.length;
		for(int i  = 0; i < arr.length; i++) {
			for(int j=i+1; j < arr.length; j++) {
				if(arr[i] == arr[j]) {
					size--;
					break;
				}
			}
		}
		int[] res = new int[size];
		int k = 0;
		for(int i = 0; i < arr.length; i++) {
			int count = 0;
			for(int j = 0; j < i; j++) {
				if(arr[i] == arr[j]) {
					count++;
					break;
				}
			}
			if(count == 0) {
				res[k++] = arr[i];
			}
		}
		
		System.out.println(Arrays.toString(res));
	}

}
