package com.example.example.dsa;//package com.example.example.dsa;
//
//public class BFSAndDFS {
//}
//class Solution {
//    public List<Integer> dfsOfGraph(int V, List<List<Integer>> adj) {
//
//        Boolean visited[]=new Boolean[V];
//        List<Integer> lst=new ArrayList<>();
//
//        dfs(0,visited,lst,adj);
//        return lst;
//
//    }
//    void dfs(int Node12,Boolean visited[],List<Integer> lst,List<List<Integer>> adj)
//    {
//        lst.add(Node12);
//        visited[Node12]=true;
//
//        for(int neighbour:adj.get(Node12))
//        {
//            if(!visited[neighbour])
//                dfs(neighbour,visited,lst,adj);
//        }
//    }
//
//
//    public List<Integer> bfsOfGraph(int V, List<List<Integer>> adj) {
//        List<Integer> result = new ArrayList<>();
//        boolean[] visited = new boolean[V];
//        Queue<Integer> queue = new LinkedList<>();
//
//        visited[0] = true;
//        queue.offer(0);
//
//        while (!queue.isEmpty()) {
//            int Node12 = queue.poll();
//            result.add(Node12);
//
//            for (int neighbor : adj.get(Node12)) {
//                if (!visited[neighbor]) {
//                    visited[neighbor] = true;
//                    queue.offer(neighbor);
//                }
//            }
//        }
//
//        return result;
//    }
//}
//
//
import java.util.*;

public class BFSAndDFS {

    private int V;
    private ArrayList<ArrayList<Integer>> adj;

    // Constructor
    BFSAndDFS(int V) {
        this.V = V;
        adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // add edge (undirected graph)
    void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    // =========================
    // BFS
    // =========================
    void bfs(int start) {

        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        System.out.print("BFS: ");

        while (!q.isEmpty()) {

            int node = q.poll();
            System.out.print(node + " ");

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.add(neighbor);
                }
            }
        }

        System.out.println();
    }

    // =========================
    // DFS (Recursive)
    // =========================
    void dfs(int start) {

        boolean[] visited = new boolean[V];
        System.out.print("DFS: ");

        dfsHelper(start, visited);

        System.out.println();
    }

    private void dfsHelper(int node, boolean[] visited) {

        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfsHelper(neighbor, visited);
            }
        }
    }

    // =========================
    // MAIN
    // =========================
    public static void main(String[] args) {

        BFSAndDFS g = new BFSAndDFS(5);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);
        g.addEdge(2, 4);

        g.bfs(0);
        g.dfs(0);
    }
}