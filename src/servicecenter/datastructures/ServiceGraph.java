package servicecenter.datastructures;

import java.util.*;

public class ServiceGraph {
    public Map<String, List<String>> graph;

    public ServiceGraph() {
        graph = new HashMap<>();
    }

    public void addVertex(String v) {
        if (!graph.containsKey(v)) {
            graph.put(v, new ArrayList<>());
        }
    }

    public void addEdge(String from, String to) {
        if (graph.containsKey(from) && graph.containsKey(to)) {
            if (!graph.get(from).contains(to)) {
                graph.get(from).add(to);
                graph.get(to).add(from);
            }
        }
    }

    public void bfs(String start) {
        if (!graph.containsKey(start)) {
            System.out.println("  ❌ Not found!");
            return;
        }
        System.out.print("  BFS: ");
        Set<String> visited = new HashSet<>();
        Queue<String> q = new LinkedList<>();
        q.add(start);
        visited.add(start);

        while (!q.isEmpty()) {
            String current = q.poll();
            System.out.print(current + " ");
            for (String neighbor : graph.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    q.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    public void dfs(String start) {
        if (!graph.containsKey(start)) {
            System.out.println("  ❌ Not found!");
            return;
        }
        System.out.print("  DFS: ");
        Set<String> visited = new HashSet<>();
        dfsRec(start, visited);
        System.out.println();
    }

    void dfsRec(String v, Set<String> visited) {
        visited.add(v);
        System.out.print(v + " ");
        for (String neighbor : graph.get(v)) {
            if (!visited.contains(neighbor)) {
                dfsRec(neighbor, visited);
            }
        }
    }

    public void display() {
        if (graph.isEmpty()) {
            System.out.println("  Graph is empty");
            return;
        }
        System.out.println("  Graph:");
        for (String v : graph.keySet()) {
            System.out.println("    " + v + " -> " + graph.get(v));
        }
    }

    public int getVertexCount() { return graph.size(); }
    public Set<String> getVertices() { return graph.keySet(); }
}