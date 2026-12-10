package com.codegnan.app.javaapp.pointers;

public class Container {
	
	public static int maxArea(int heights[]) {
		
		int left=0;
		int right=heights.length-1;
		int maxArea=0;
		
		while(left<right) {
			
			int area=Math.min(heights[left], heights[right])*(right-left);
			maxArea=Math.max(area, maxArea);
			if(heights[left]<heights[right]) {
				left++;
				
			}
			else {
				right--;
			}
		}
		return maxArea;
	}

	public static void main(String[] args) {
		
		int[] heights= {1,2,3,4,5,6,7,8};
		
		System.out.println("max Area:"+maxArea(heights));
		
	}

}
