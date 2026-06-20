//package com.example.example.dsa;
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
//    void dfs(int node,Boolean visited[],List<Integer> lst,List<List<Integer>> adj)
//    {
//        lst.add(node);
//        visited[node]=true;
//
//        for(int neighbour:adj.get(node))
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
//            int node = queue.poll();
//            result.add(node);
//
//            for (int neighbor : adj.get(node)) {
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
