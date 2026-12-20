package org.arrayprogram;

import java.util.Arrays;

public class MaxEle {

	public static void main(String[] args) {
		int[] arr = {10, 30, 50, 20, 40};
		int maxEle = Integer.MIN_VALUE;
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] > maxEle) {
				maxEle = arr[i];
			}
		}
		System.out.println("Max element from "+Arrays.toString(arr)+ " is "+maxEle);
	}

}
