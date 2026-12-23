package org.arrayprogram;

public class Demo3 {

	public static void main(String[] args) {
		int[] arr = {1, 5, 4, 3, 2, 1, 7, 4};
		int smallest = arr[0];
		int secondSmallest = arr[0];
		for(int i = 0; i < arr.length; i++) {
			if(smallest >= arr[i]) {
				secondSmallest = smallest;
				smallest = arr[i];
			}
//			else if(smallest > arr[i] && secondSmallest < arr[i]) {
//				if()
//				secondSmallest = arr[i];
//			}
			else if(secondSmallest > arr[i] || arr[i] < smallest) {
				secondSmallest = arr[i];			
			}
		}
		System.out.println("Smallest : "+smallest);
		System.out.println("Second smallest : "+secondSmallest);
	}

}
