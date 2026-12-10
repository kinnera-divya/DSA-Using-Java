package com.codegnan.app.javaapp.lists;

public class InsertCase {
	
	//insert at begin
	public ListNode InsertBegin(ListNode head,int ValueToInsert) {
		
		ListNode newNode=new ListNode(ValueToInsert);
		newNode.next=head;
		head=newNode;
		return head;
	}

	//insert at the position
	public ListNode InsertAtPosition(ListNode head,int position,int ValueToInsert) {
		
		ListNode newNode=new ListNode(ValueToInsert);
		
		ListNode temp=head;
		for(int i=1;i<position;i++) {
			temp=temp.next;
		}
		
		newNode.next=temp.next;
		temp.next=newNode;
		return head;
	}
	
	//insert at end
	public ListNode InsertEnd(ListNode head,int ValueToInsert) {
		
		ListNode newNode=new ListNode(ValueToInsert);
		
		ListNode temp=head;
		while(temp.next!=null) {
			temp=temp.next;
		}
		temp.next=newNode;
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
		
		InsertCase ic=new InsertCase();
		ListNode head=l1;
		System.out.print("before inserting: ");
		ic.traverse(head);
		
		System.out.println();
		// Insert at beginning
		head = ic.InsertBegin(head, 1);

        System.out.print("After inserting at beginning: ");
        ic.traverse(head);
        
        System.out.println();
        // Insert at position
        head = ic.InsertAtPosition(head, 3, 6);

        System.out.print("After inserting at position 3: ");
        ic.traverse(head);
        
        System.out.println();
        // Insert at end
        head = ic.InsertEnd(head, 14);

        System.out.print("After inserting at end: ");
        ic.traverse(head);

	}

}
