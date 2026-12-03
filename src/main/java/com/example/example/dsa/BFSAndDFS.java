
package com.example.example.dsa;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BFSAndDFS {

    // Total number of vertices in the graph
    private int V;

    // Adjacency List to store graph connections
    // Each index represents a vertex.
    // The list at that index contains its neighbouring vertices.
    private ArrayList<ArrayList<Integer>> adj;

    // Constructor
    BFSAndDFS(int V) {

        this.V = V;

        // Initialize the adjacency list
        adj = new ArrayList<ArrayList<Integer>>();

        // Create an empty list for every vertex
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<Integer>());
        }
    }

    // ------------------------------------------------
    // ADD EDGE
    // ------------------------------------------------
    // Adds an edge between two vertices.
    // This is an UNDIRECTED graph.
    // So if 0 is connected to 1:
    // 0 -> 1 and 1 -> 0
    void addEdge(int u, int v) {

        adj.get(u).add(v);
        adj.get(v).add(u);
    }


    // ------------------------------------------------
    // BFS - BREADTH FIRST SEARCH
    // ------------------------------------------------
    // BFS visits nodes level by level.
    // It uses a QUEUE (FIFO - First In First Out).
    //
    // Example:
    //        0
    //       / \
    //      1   2
    //     / \   \
    //    3   4
    //
    // BFS: 0 1 2 3 4

    void bfs(int start) {

        // Keeps track of visited vertices
        // Initially all values are false
        boolean[] visited = new boolean[V];

        // Queue stores vertices waiting to be visited
        Queue<Integer> q = new LinkedList<Integer>();

        // Mark starting vertex as visited
        visited[start] = true;

        // Insert starting vertex into queue
        q.add(start);

        System.out.print("BFS: ");

        // Continue until queue becomes empty
        while (!q.isEmpty()) {

            // Remove the first element from queue
            int node = q.poll();

            // Process the current node
            System.out.print(node + " ");

            // Visit all neighbours of current node
            for (int neighbor : adj.get(node)) {

                // If neighbour is not visited
                if (!visited[neighbor]) {

                    // Mark it visited before adding to queue
                    visited[neighbor] = true;

                    // Add neighbour to queue
                    q.add(neighbor);
                }
            }
        }

        System.out.println();
    }


    // ------------------------------------------------
    // DFS - DEPTH FIRST SEARCH (RECURSIVE)
    // ------------------------------------------------
    // DFS goes as deep as possible before backtracking.
    // It uses RECURSION (call stack).
    //
    // Example:
    //        0
    //       / \
    //      1   2
    //     / \   \
    //    3   4
    //
    // DFS: 0 1 3 4 2

    void dfs(int start) {

        // Keeps track of visited vertices
        boolean[] visited = new boolean[V];

        System.out.print("DFS: ");

        // Call recursive helper method
        dfsHelper(start, visited);

        System.out.println();
    }


    // Recursive DFS helper method
    private void dfsHelper(int node, boolean[] visited) {

        // Step 1: Mark current node as visited
        visited[node] = true;

        // Step 2: Print current node
        System.out.print(node + " ");

        // Step 3: Visit all neighbouring vertices
        for (int neighbor : adj.get(node)) {

            // If neighbour is not visited
            if (!visited[neighbor]) {

                // Recursively visit that neighbour
                dfsHelper(neighbor, visited);
            }
        }

        // Once all neighbours are visited,
        // recursion automatically backtracks.
    }


    // ------------------------------------------------
    // MAIN METHOD
    // ------------------------------------------------
    public static void main(String[] args) {

        // Create graph with 5 vertices: 0, 1, 2, 3, 4
        BFSAndDFS g = new BFSAndDFS(5);

        // Add edges between vertices
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);
        g.addEdge(2, 4);

        // Perform BFS traversal starting from vertex 0
        g.bfs(0);

        // Perform DFS traversal starting from vertex 0
        g.dfs(0);
    }
}
