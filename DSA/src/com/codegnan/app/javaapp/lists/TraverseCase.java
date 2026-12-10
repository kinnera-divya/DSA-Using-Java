package com.codegnan.app.javaapp.lists;

public class TraverseCase {
	
	public void traverse(ListNode head) {
		
		ListNode temp=head;
		while(temp!=null) {
			System.out.print(temp.value+"->");
			temp=temp.next;
		}
	}

	public static void main(String[] args) {
		
		ListNode l1=new ListNode(7);
		ListNode l2=new ListNode(8);
		ListNode l3=new ListNode(3);
		ListNode l4=new ListNode(2);
		
		l1.next=l2;
		l2.next=l3;
		l3.next=l4;
		l4.next=null;
		
		ListNode head=l1;
		TraverseCase tc=new TraverseCase();
		tc.traverse(head);

	}

}
