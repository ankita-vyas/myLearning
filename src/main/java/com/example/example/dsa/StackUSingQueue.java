package com.example.example.dsa;

import java.util.LinkedList;
import java.util.Queue;

public class StackUSingQueue {

    private Queue<Integer> queue;

    public StackUSingQueue() {
        queue = new LinkedList<>();
    }

    // Push element x onto stack.
    public void push(int x) {
        queue.add(x);
        int size = queue.size();
        // Rotate the queue to make the last added element come to front
        for (int i = 0; i < size - 1; i++) {
            queue.add(queue.remove());
        }
    }

    // Removes the element on top of the stack and returns it.
    public int pop() {
        return queue.remove();
    }

    // Get the top element.
    public int top() {
        return queue.peek();
    }

    // Returns whether the stack is empty.
    public boolean empty() {
        return queue.isEmpty();
    }

    // For testing
    public static void main(String[] args) {
        StackUSingQueue stack = new StackUSingQueue();
        stack.push(1);
        stack.push(2);
        System.out.println(stack.top());   // returns 2
        System.out.println(stack.pop());   // returns 2
        System.out.println(stack.empty()); // returns false
    }
}

