package com.codegnan.app.javaapp.lists;

public class ReverseList {
	
	public ListNode Reverse(ListNode head) {
		
		if(head==null) {
			return null;
		}
		if(head.next==null) {
			return head;
		}
		ListNode preNode=null;
		ListNode currNode=head;
		
		while(currNode!=null) {
			ListNode nextNode=currNode.next;
			currNode.next=preNode;
			preNode=currNode;
			currNode=nextNode;
		}
		head=preNode;
		return head;
	}
	public void traverse(ListNode head) {
			
			ListNode temp=head;
			while(temp!=null) {
				System.out.print(temp.value+"->");
				temp=temp.next;
			}
		}

	public static void main(String[] args) {
		 
		ListNode l1=new ListNode(2);
		ListNode l2=new ListNode(4);
		ListNode l3=new ListNode(8);
		ListNode l4=new ListNode(10);
		ListNode l5=new ListNode(12);
		
		l1.next=l2;
		l2.next=l3;
		l3.next=l4;
		l4.next=l5;
		l5.next=null;
		
		ReverseList rr=new ReverseList();
		ListNode head=l1;
		System.out.print("before reversing: ");
		rr.traverse(head);
		
		System.out.println();
		head=rr.Reverse(head);
		
		System.out.print("After reversing: ");
        rr.traverse(head);
	}

}
