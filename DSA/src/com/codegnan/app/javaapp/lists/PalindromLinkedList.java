
package com.codegnan.app.javaapp.lists;

public class PalindromLinkedList {

    public static class ListNode {

        int val;
        ListNode next;

        public ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // Traverse linked list
    public void traverse(ListNode node) {

        while (node != null) {
            System.out.print(node.val + "->");
            node = node.next;
        }

        System.out.println("null");
    }

    // Check palindrome
    public boolean isPalindrome(ListNode node) {

        int count = 0;

        ListNode temp = node;

        // Count number of nodes
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        // Store elements in array
        int[] arr = new int[count];

        temp = node;

        for (int i = 0; i < count; i++) {
            arr[i] = temp.val;
            temp = temp.next;
        }

        // Compare first and last elements
        int start = 0;
        int end = count - 1;

        while (start < end) {

            if (arr[start] != arr[end]) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    public static void main(String[] args) {

        ListNode l1 = new ListNode(1);
        ListNode l2 = new ListNode(2);
        ListNode l3 = new ListNode(2);
        ListNode l4 = new ListNode(1);

        l1.next = l2;
        l2.next = l3;
        l3.next = l4;

        PalindromLinkedList pl = new PalindromLinkedList();

        System.out.print("Linked List: ");
        pl.traverse(l1);

        if (pl.isPalindrome(l1)) {
            System.out.println("It is a Palindrome");
        } else {
            System.out.println("It is not a Palindrome");
        }
    }
}

