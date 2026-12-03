package com.example.example.dsa;

import java.util.*;

class Node12 {
    int key, value;
    Node12 prev, next;

    Node12(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

public class LRUCache {

    private final int capacity;
    private Map<Integer, Node12> map;

    private Node12 head, tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();

        head = new Node12(0, 0);
        tail = new Node12(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    // get value
    public int get(int key) {
        if (!map.containsKey(key)) return -1;

        Node12 node = map.get(key);
        remove(node);
        insertToHead(node);

        return node.value;
    }

    // put value
    public void put(int key, int value) {

        if (map.containsKey(key)) {
            remove(map.get(key));
        }

        if (map.size() == capacity) {
            Node12 lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }

        Node12 newNode = new Node12(key, value);
        insertToHead(newNode);
        map.put(key, newNode);
    }

    // remove node
    private void remove(Node12 node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // insert at front (most recent)
    private void insertToHead(Node12 node) {
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1)); // 1

        cache.put(3, 3); // removes key 2
        System.out.println(cache.get(2)); // -1
    }
}