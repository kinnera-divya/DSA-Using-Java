package com.codegnan.app.javaapp.lists;

public class ListNode {
	
	int value;
	ListNode next;
	
	public ListNode(int data) {
		this.value=data;
	}

	public static void main(String[] args) {
		
		ListNode l1=new ListNode(2);
		ListNode l2=new ListNode(4);
		ListNode l3=new ListNode(6);
		ListNode l4=new ListNode(8);
		
		l1.next=l2;
		l2.next=l3;
		l3.next=l4;
		l4.next=null;
		
		ListNode ptr=l1;
		
		while(ptr!=null) {
			
			System.out.print(ptr.value+"->");
			ptr=ptr.next;
		}

	}

}
