package com.codegnan.app.javaapp.pointers;

public class Palindrom_Pointers {
	
	public static void CheckPalindrom(String s) {
		
		int left=0;
		int right=s.length()-1;
		
		while(left<right) {
			
			if(s.charAt(left)!=s.charAt(right)) {
				
				System.out.println("notpalindrom");
				return;
				
			}
			
			left++;
			right--;
		}
		
		System.out.println("palindrom");
	}
	
	public static void main(String[] args) {
		
		String s="level";
		CheckPalindrom(s);
	}

}
