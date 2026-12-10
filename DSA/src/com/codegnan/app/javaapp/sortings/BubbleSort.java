package com.codegnan.app.javaapp.sortings;

import java.util.Arrays;

public class BubbleSort {
	
	public static void main(String[] args) {
		
		int arr[]= {6,5,4,3,1,2};
		boolean swapped;
		
		for(int i=0;i<arr.length-1;i++) {
			
			swapped=true;
			
			for(int j=0;j<arr.length-i-1;j++) {
				
				if(arr[j]>arr[j+1]) {
					
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
			if(!swapped) {
				break;
			}
		}
		System.out.println(Arrays.toString(arr));
	}
}
