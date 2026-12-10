package com.codegnan.app.javaapp.pointers;

public class ReverseOfString {
	
	public static String reversed(String s) {
		
		char[] ch=s.toCharArray();
		int left=0;
		int right=ch.length-1;
		
		while(left<right) {
			
			char temp=ch[left];
			ch[left]=ch[right];
			ch[right]=temp;
			
			left++;
			right--;
		}
		return new String(ch);
	}

	public static void main(String[] args) {
		
		String s="welcome";
	
		s=reversed(s);
		
		System.out.println(s);
	}

}
