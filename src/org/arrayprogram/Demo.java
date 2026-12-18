package org.arrayprogram;

import java.util.Arrays;

public class Demo {
	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50};
		int[] resArr = new int[arr.length/2];
		int c = 0;
		for(int i=0; i<arr.length;i++) {
			if(i%2!=0) {
				resArr[c] = arr[i];
				c++;
			}
 		}
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(resArr));
	}
}
