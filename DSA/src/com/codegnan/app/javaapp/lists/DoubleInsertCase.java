package com.codegnan.app.javaapp.lists;

import com.codegnan.app.javaapp.lists.DoubleLinkedList.DoubleListNode;

public class DoubleInsertCase {
	
	public void traverseFromBegin(DoubleListNode node) {
		while(node.prev!=null) {
			node=node.prev;
		}
		DoubleListNode temp=node;
		while(node!=null) {
			System.out.print(node.val+"<->");
			node=node.next;
		}
	}
	
	public void traverseFromEnd(DoubleListNode node) {
		while(node.next!=null) {
			node=node.next;
		}
		DoubleListNode temp=node;
		while(node!=null) {
			System.out.print(node.val+"<->");
			node=node.prev;
		}
	}
	
	//insert at begin
	public DoubleListNode InsertBegin(DoubleListNode node,int ValToInsert) {
		
		while(node.prev!=null) {
			node=node.prev;
		}
		DoubleListNode temp=new DoubleListNode(ValToInsert);
		temp.next=node;
		node.prev=temp;
		return temp;//new head position
	}

	//insert at the position
	public void InsertAtPosition(DoubleListNode node,int pos,int ValToInsert) {
		
		while(node.prev!=null) {
			node=node.prev;
		}
		for(int i=1;i<pos-1;i++) {
			node=node.next;
		}
		DoubleListNode temp=new DoubleListNode(ValToInsert);
		temp.next=node.next;
		temp.prev=node;
		node.next.prev=temp;
		node.next=temp;
		
	}
	
	//insert at end
	public void InsertEnd(DoubleListNode node,int ValToInsert){
		
		while(node.next!=null) {
			node=node.next;
		}
		
		DoubleListNode temp=new DoubleListNode(ValToInsert);
		node.next=temp;
		temp.prev=node;
	}

	public static void main(String[] args) {
		
		DoubleListNode l1=new DoubleListNode(2);
		DoubleListNode l2=new DoubleListNode(4);
		DoubleListNode l3=new DoubleListNode(8);
		
		l1.next=l2;
		l2.prev=l1;
		
		l2.next=l3;
		l3.prev=l2;
		
		DoubleInsertCase dc=new DoubleInsertCase();
		System.out.print("traverse from begging: ");
		dc.traverseFromBegin(l3);
		System.out.println();
		System.out.print("traverse from end: ");
		dc.traverseFromEnd(l1);
		
		System.out.println();
		
		DoubleListNode tt = dc.InsertBegin(l1, 12);
        System.out.print("insert Begin: ");
        dc.traverseFromBegin(tt);

        System.out.println();
        dc.InsertAtPosition(tt, 3, 99);
        System.out.print("insert at position 3: ");
        dc.traverseFromBegin(tt);

        System.out.println();
        dc.InsertEnd(tt, 50); 
        System.out.print("insert End: ");
        dc.traverseFromBegin(tt);
	}
}

