package com.codegnan.app.javaapp.lists;

public class DeleteCase {
	//Delete at begin
	public ListNode DeleteBegin(ListNode head) {
		head=head.next;
		return head;
	}

	//Delete at the position
	public ListNode DeletePosition(ListNode head,int position) {
		ListNode temp=head;
		for(int i=1;i<position-1;i++) {
			temp=temp.next;
		}
		ListNode nodetoDelete=temp.next;
		ListNode nextNode=nodetoDelete.next;
		temp.next=nextNode;
		return head;
	}
	
	//Delete at end
	public ListNode DeleteEnd(ListNode head) {
		
		ListNode temp=head;
		while(temp.next.next!=null) {
			temp=temp.next;
		}
		temp.next=null;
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
		
		DeleteCase dc=new DeleteCase();
		ListNode head=l1;
		System.out.print("before deleting: ");
		dc.traverse(head);
		
		System.out.println();
		// Delete at beginning
		head = dc.DeleteBegin(head);

        System.out.print("After deleting at beginning: ");
        dc.traverse(head);
        
        System.out.println();
        // Delete at position
        head = dc.DeletePosition(head,3);

        System.out.print("After deleting at position 3: ");
        dc.traverse(head);
        
        System.out.println();
        // Delete at end
        head = dc.DeleteEnd(head);

        System.out.print("After deleting at end: ");
        dc.traverse(head);

	}

}

