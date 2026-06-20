package com.example.example.dsa;

class stack
{
    int arr[]=new int[1000];
    int top=-1;

    void push(int num)
    {
        top++;
        arr[top]=num;
    }
    int pop(){
        int x=arr[top];
        top--;
        return x;
    }
    int size()
    {
        return top+1;
    }
    int top()
    {
        return arr[top];
    }
}
public class StackAndQueueUsingArray {

    public static void main(String args[])
    {
            stack s=new stack();
            s.push(5);
            s.push(10);
            s.push(15);
            s.push(20);
            System.out.println(s.top());
        System.out.println(s.size());


        ArrayQueue queue = new ArrayQueue(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.printQueue(); // 10 20 30

        System.out.println("Dequeued: " + queue.dequeue()); // 10
        queue.printQueue(); // 20 30

        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60);
        queue.printQueue(); // 20 30 40 50 60

        queue.enqueue(70); // Overflow
    }
}

 class ArrayQueue {
     private int[] queueArray;
     private int front;
     private int rear;
     private int capacity;
     private int count;

     // Constructor
     public ArrayQueue(int size) {
         capacity = size;
         queueArray = new int[size];
         front = 0;
         rear = -1;
         count = 0;
     }

     // Add element to queue
     public void enqueue(int value) {
         if (isFull()) {
             System.out.println("Queue Overflow! Cannot enqueue: " + value);
             return;
         }

         rear = (rear + 1) % capacity;
         queueArray[rear] = value;
         count++;
     }

     // Remove element from front
     public int dequeue() {
         if (isEmpty()) {
             System.out.println("Queue Underflow! Cannot dequeue.");
             return -1;
         }

         int value = queueArray[front];
         front = (front + 1) % capacity;
         count--;
         return value;
     }

     // Get front element
     public int peek() {
         if (isEmpty()) {
             System.out.println("Queue is empty.");
             return -1;
         }
         return queueArray[front];
     }

     // Check if queue is empty
     public boolean isEmpty() {
         return (count == 0);
     }

     // Check if queue is full
     public boolean isFull() {
         return (count == capacity);
     }

     // Size of queue
     public int size() {
         return count;
     }

     // Print queue
     public void printQueue() {
         if (isEmpty()) {
             System.out.println("Queue is empty.");
             return;
         }

         System.out.print("Queue: ");
         for (int i = 0; i < count; i++) {
             int index = (front + i) % capacity;
             System.out.print(queueArray[index] + " ");
         }
         System.out.println();
     }
 }
    // Main method to test
