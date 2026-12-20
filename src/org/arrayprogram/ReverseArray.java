package org.arrayprogram;

import java.util.Arrays;

public class ReverseArray {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5};
		int[] rev = new int[arr.length];
		int k = 0;
		for(int i = arr.length-1; i >= 0; i--) {
			rev[k++] = arr[i];
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(rev));
	}
}
