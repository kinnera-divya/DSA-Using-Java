
package com.codegnan.app.javaapp.lists;

import com.codegnan.app.javaapp.lists.CircularDoubleLinkedList.DoubleListNode;

public class CircularInsertCase {

    // Traverse from beginning
    public void traverseFromBegin(DoubleListNode node) {

        if (node == null) {
            System.out.println("List is empty");
            return;
        }

        // Find head
        while (node.prev != null && node.prev.next != node) {
            node = node.prev;
        }

        DoubleListNode temp = node;

        do {
            System.out.print(node.val + "<->");
            node = node.next;
        } while (node != temp);

        System.out.println("(back to head)");
    }

    // Traverse from end
    public void traverseFromEnd(DoubleListNode node) {

        if (node == null) {
            System.out.println("List is empty");
            return;
        }

        // Find tail
        while (node.next != null && node.next.prev != node) {
            node = node.next;
        }

        DoubleListNode temp = node;

        do {
            System.out.print(node.val + "<->");
            node = node.prev;
        } while (node != temp);

        System.out.println("(back to tail)");
    }

    // Insert at beginning
    public DoubleListNode InsertBegin(
            DoubleListNode node, int ValToInsert) {

        DoubleListNode temp = new DoubleListNode(ValToInsert);

        if (node == null) {
            temp.next = temp;
            temp.prev = temp;
            return temp;
        }

        // Find head
        while (node.prev.next != node) {
            node = node.prev;
        }

        DoubleListNode tail = node.prev;

        temp.next = node;
        temp.prev = tail;

        tail.next = temp;
        node.prev = temp;

        return temp; // New head
    }

    // Insert at a particular position (1-based)
    public DoubleListNode InsertAtPosition(
            DoubleListNode node, int pos, int ValToInsert) {

        if (pos < 1) {
            throw new IllegalArgumentException("Invalid position");
        }

        if (node == null) {
            if (pos == 1) {
                return InsertBegin(null, ValToInsert);
            }
            throw new IllegalArgumentException("Invalid position");
        }

        // Find head
        while (node.prev.next != node) {
            node = node.prev;
        }

        if (pos == 1) {
            return InsertBegin(node, ValToInsert);
        }

        DoubleListNode tempNode = node;

        // Move to the node before the insertion position
        for (int i = 1; i < pos - 1; i++) {
            tempNode = tempNode.next;

            if (tempNode == node) {
                throw new IllegalArgumentException("Invalid position");
            }
        }

        DoubleListNode temp = new DoubleListNode(ValToInsert);

        temp.next = tempNode.next;
        temp.prev = tempNode;

        tempNode.next.prev = temp;
        tempNode.next = temp;

        return node;
    }

    // Insert at end
    public DoubleListNode InsertEnd(
            DoubleListNode node, int ValToInsert) {

        if (node == null) {
            return InsertBegin(null, ValToInsert);
        }

        // Find head
        while (node.prev.next != node) {
            node = node.prev;
        }

        DoubleListNode tail = node.prev;

        DoubleListNode temp = new DoubleListNode(ValToInsert);

        temp.next = node;
        temp.prev = tail;

        tail.next = temp;
        node.prev = temp;

        return node;
    }

    public static void main(String[] args) {

        DoubleListNode l1 = new DoubleListNode(2);
        DoubleListNode l2 = new DoubleListNode(4);
        DoubleListNode l3 = new DoubleListNode(8);

        l1.next = l2;
        l2.prev = l1;

        l2.next = l3;
        l3.prev = l2;

        // Make circular
        l3.next = l1;
        l1.prev = l3;

        CircularInsertCase dc = new CircularInsertCase();

        System.out.print("Traverse from beginning: ");
        dc.traverseFromBegin(l1);

        System.out.print("Traverse from end: ");
        dc.traverseFromEnd(l3);

        // Insert at beginning
        DoubleListNode tt = dc.InsertBegin(l1, 12);

        System.out.print("Insert Begin: ");
        dc.traverseFromBegin(tt);

        // Insert at position 3
        tt = dc.InsertAtPosition(tt, 3, 99);

        System.out.print("Insert at position 3: ");
        dc.traverseFromBegin(tt);

        // Insert at end
        tt = dc.InsertEnd(tt, 50);

        System.out.print("Insert End: ");
        dc.traverseFromBegin(tt);
    }
}

