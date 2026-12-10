
package com.codegnan.app.javaapp.lists;

public class CircularDoubleLinkedList {

    public static class DoubleListNode {
        int val;
        DoubleListNode next;
        DoubleListNode prev;

        public DoubleListNode(int val) {
            this.val = val;
            this.next = null;
            this.prev = null;
        }

        public DoubleListNode() {
        }

        // Traverse in forward direction
        public void traverseBegin(DoubleListNode node) {
            if (node == null) {
                System.out.println("List is empty");
                return;
            }

            DoubleListNode temp = node;

            do {
                System.out.print(temp.val + "->");
                temp = temp.next;
            } while (temp != node);

            System.out.println("(back to head)");
        }

        // Traverse in backward direction
        public void traverseEnd(DoubleListNode node) {
            if (node == null) {
                System.out.println("List is empty");
                return;
            }

            DoubleListNode temp = node;

            do {
                System.out.print(temp.val + "->");
                temp = temp.prev;
            } while (temp != node);

            System.out.println("(back to tail)");
        }
    }

    public static void main(String[] args) {

        DoubleListNode l1 = new DoubleListNode(3);
        DoubleListNode l2 = new DoubleListNode(5);
        DoubleListNode l3 = new DoubleListNode(6);

        l1.next = l2;
        l2.prev = l1;

        l2.next = l3;
        l3.prev = l2;

        // Make the list circular
        l3.next = l1;
        l1.prev = l3;

        DoubleListNode dl = new DoubleListNode();

        System.out.print("Traverse from beginning: ");
        dl.traverseBegin(l1);

        System.out.print("Traverse from end: ");
        dl.traverseEnd(l3);
    }
}

