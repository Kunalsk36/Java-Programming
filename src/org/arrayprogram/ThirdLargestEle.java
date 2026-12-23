package org.arrayprogram;

public class ThirdLargestEle {

	public static void main(String[] args) {
		int[] arr = {50, 40, 50, 30, 20};
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		int thirdLargest = Integer.MIN_VALUE;
		
		for(int i = 0; i < arr.length; i++) {
			if(largest < arr[i]) {
				thirdLargest = secondLargest;
				secondLargest = largest;
				largest = arr[i];
			}
			else if(secondLargest < arr[i] && arr[i] != largest) {
				thirdLargest = secondLargest;
				secondLargest = arr[i];
			}
			else if(thirdLargest < arr[i] && arr[i] != secondLargest && arr[i] != largest) {
				thirdLargest = arr[i];
			}
		}
		System.out.println("Largest : "+largest);
		System.out.println("Second Largest : "+secondLargest);
		System.out.println("Third Largest : "+thirdLargest);
	}

}
