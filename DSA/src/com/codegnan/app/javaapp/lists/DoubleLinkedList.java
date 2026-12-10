package com.codegnan.app.javaapp.lists;

public class DoubleLinkedList {
 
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

        public void traverseBegin(DoubleListNode node) {
            DoubleListNode temp = node;
            while (temp != null) {
                System.out.print(temp.val + "->");
                temp = temp.next;
            }
            System.out.println("null");
        }

        public void traverseEnd(DoubleListNode node) {
            DoubleListNode temp = node;
            while (temp != null) {
                
                System.out.print(temp.val + "->");
                temp = temp.prev;
            }
            System.out.println("null");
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

        DoubleListNode dl = new DoubleListNode();
        
        DoubleListNode hh = l1;
        dl.traverseBegin(hh);

        DoubleListNode ee = l3;
        dl.traverseEnd(ee);
    }
}
