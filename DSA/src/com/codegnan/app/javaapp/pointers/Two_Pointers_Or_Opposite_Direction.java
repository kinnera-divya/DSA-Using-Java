package com.codegnan.app.javaapp.pointers;

import java.util.Arrays;

public class Two_Pointers_Or_Opposite_Direction {
	
	public static void PairSum(int[] arr,int target) {
		Arrays.sort(arr);
		int left=0;
		int right=arr.length-1;
		
		while(left<right) {
			
			int sum=arr[left]+arr[right];
			
			if(sum==target) {
				
				System.out.println("pairs are: "+arr[left]+" "+arr[right]);
				left++;
				right--;
			}
			else if(sum<target) {
				left++;
			}
			else {
				right--;
			}
		}
	}

	public static void main(String[] args) {
		
		int[] arr= {1,2,4,3,5,6,7,8};
		
		int target=10;
		
		PairSum(arr,target);
		
	}

}
