package org.allincodec.java.graphs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Graph Valid Tree
 *
 * <h2>Problem Statement</h2>
 * Given n nodes labeled 0 to n-1 and a list of undirected edges, determine whether
 * these edges form a valid tree - i.e., the graph is fully connected and contains no
 * cycles. A graph with n nodes is a valid tree iff it has exactly n-1 edges and every
 * node is reachable from any starting node (verified here via DFS from node 0).
 *
 * <h3>Example</h3>
 * <pre>
 * edges = {{0,1},{0,2},{0,3},{1,4}} -> true (valid tree)
 * </pre>
 */
public class ValidGraphTree {

    public boolean isValidGraphTree(int[][] edges) {

        Map<Integer, List<Integer>> graph = new HashMap<>();
        Set<Integer> nodes = new HashSet<>();

        for(int i=0; i < edges.length; i++) {
            graph.computeIfAbsent(edges[i][0],(k) -> new ArrayList<>()).add(edges[i][1]);
            graph.computeIfAbsent(edges[i][1],(k) -> new ArrayList<>()).add(edges[i][0]);
            nodes.add(edges[i][0]);
            nodes.add(edges[i][1]);
        }

        int n = nodes.size();
        if (edges.length != n - 1) return false;

        boolean[] visited = new boolean[n];
        int visitedCount = dfs(graph, 0,visited);
        return visitedCount == n;
    }

    private int dfs(Map<Integer, List<Integer>> graph, int node, boolean[] visited) {
        if(visited[node]) return 0;

        visited[node] = true;
        int count = 0;
        List<Integer> ns = graph.get(node);
        if(ns != null) {
            for (int n : ns) {
                count += dfs(graph, n, visited);
            }
        }
        return count+1;
    }


    public static void main(String[] args) {
        ValidGraphTree validGraphTree = new ValidGraphTree();
        int[][] edges = {{0,1},{0,2},{0,3},{1,4}};
        System.out.println(validGraphTree.isValidGraphTree(edges));
    }
}
