package com.example.example.dsa;

class Node11
{
    int val;
    Node1 next;
    Node11(int val)
    {
        this.val=val;
        this.next=null;
    }

}
public class PalindromeLinkedList {

    public static void main(String args[]) {
        Node1 head;
        Node1 n1 = new Node1(20);
        Node1 n2 = new Node1(30);
        Node1 n3 = new Node1(40);
        Node1 n4 = new Node1(30);
        Node1 n5 = new Node1(20);
        n1.next=n2;
        n2.next=n3;
        n3.next=n4;
        n4.next=n5;
        head=n1;
        while(head!=null )
        {
            System.out.println(head.val);
            head=head.next;
        }
        Node1 mid=findMiddleOfList(head);

        reverseLinkList(mid);
        printLinkList(head);


    }

    private static Node1 findMiddleOfList(Node1 head) {

        Node1 fast=head;
        Node1 slow=head;
        while(fast!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;

    }

    private static void                     reverseLinkList(Node1 head) {
        System.out.println("Reverse linked list");

        Node1 temp=head;
        Node1 prev=null;
        while(temp!=null)
        {
            Node1 front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        printLinkList(prev);

    }


    static void printLinkList(Node1 head)
    {
        while(head!=null )
        {
            System.out.println(head.val);
            head=head.next;
        }
    }
}

/*
public class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

public class PalindromeLinkedList {
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;

        // Step 1: Find the middle
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse second half
        ListNode secondHalf = reverse(slow);

        // Step 3: Compare first and second halves
        ListNode firstHalf = head;
        while (secondHalf != null) {
            if (firstHalf.val != secondHalf.val)
                return false;
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }

        return true;
    }

    // Helper to reverse a linked list
    private ListNode reverse(ListNode head) {
        ListNode prev = null;
        while (head != null) {
            ListNode nextTemp = head.next;
            head.next = prev;
            prev = head;
            head = nextTemp;
        }
        return prev;
    }
}
*/

