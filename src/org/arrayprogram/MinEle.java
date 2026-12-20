package org.arrayprogram;

import java.util.Arrays;

public class MinEle {

	public static void main(String[] args) {
		int[] arr = {10, 5, 20, 6, 4};
		int minEle = Integer.MAX_VALUE;
		for(int i = 0; i < arr.length; i++) {
			if(minEle > arr[i]) {
				minEle = arr[i];
			}
		}
		
		System.out.println("Minimum Element from Array : "+Arrays.toString(arr)+" is "+minEle);
	}

}
