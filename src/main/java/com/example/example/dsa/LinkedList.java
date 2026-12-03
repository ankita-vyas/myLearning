package com.example.example.dsa;

/*class Node1
{
    int val;
    Node1 next;
    Node1(int val)
    {
        this.val=val;
        this.next=null;
    }

}*/
public class LinkedList {

    public static void main(String args[]) {
        Node1 head;
        Node1 n1 = new Node1(20);
        Node1 n2 = new Node1(30);
        Node1 n3 = new Node1(40);
        n1.next = n2;
        n2.next = n3;
        head = n1;

        //printLinkList(head);
        insertNewNode1AtBeg(head);
        insertNewNode1AtEnd(head);
        insertNewNode1AfterElement(head);
        reverseLinkList(head);
    }

    private static void reverseLinkList(Node1 head) {
        System.out.println("Reserve linked list");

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

    private static void insertNewNode1AfterElement(Node1 head) {
        System.out.println("Print at any position");
        Node1 newNode1=new Node1(35);
        Node1 current=head;
        while(current.val!=30)
        {
            current=current.next;
        }
        newNode1.next=current.next;
        current.next=newNode1;
        printLinkList(head);

    }

    private static void insertNewNode1AtEnd(Node1 head) {

        System.out.println("Insert node at end");
        Node1 newAtEnd=new Node1(50);
        Node1 current=head;
        while(current.next!=null)
        {
            current=current.next;
        }
        current.next=newAtEnd;
        newAtEnd.next=null;
        printLinkList(head);
    }

    private static void insertNewNode1AtBeg(Node1 head) {

        System.out.println("Inser Node1 at Beg");
      //  Node1 temp=head;
        Node1 newNode1=new Node1(10);

        newNode1.next=head;
        head=newNode1;

        printLinkList(newNode1);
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
