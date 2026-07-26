package servicecenter.datastructures;

import java.util.*;

public class ServiceGraph {
    private Map<String, List<String>> adjacencyList;
    private int vertexCount;

    // Constructor
    public ServiceGraph() {
        adjacencyList = new HashMap<>();
        vertexCount = 0;
    }

    // Add vertex
    public void addVertex(String vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            adjacencyList.put(vertex, new ArrayList<>());
            vertexCount++;
            System.out.println("Vertex " + vertex + " added successfully!");
        } else {
            System.out.println("Vertex " + vertex + " already exists!");
        }
    }

    // Add edge
    public void addEdge(String from, String to) {
        if (!adjacencyList.containsKey(from)) {
            System.out.println("Vertex " + from + " does not exist!");
            return;
        }
        if (!adjacencyList.containsKey(to)) {
            System.out.println("Vertex " + to + " does not exist!");
            return;
        }

        adjacencyList.get(from).add(to);
        // For undirected graph, also add reverse edge
        adjacencyList.get(to).add(from);
        System.out.println("Edge added between " + from + " and " + to);
    }

    // BFS Traversal
    public void bfs(String startVertex) {
        if (!adjacencyList.containsKey(startVertex)) {
            System.out.println("Vertex " + startVertex + " does not exist!");
            return;
        }

        System.out.println("=== BFS Traversal from " + startVertex + " ===");

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        queue.offer(startVertex);
        visited.add(startVertex);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.print(current + " ");

            for (String neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }
        System.out.println();
        System.out.println("Total vertices visited: " + visited.size());
    }

    // DFS Traversal (Recursive)
    public void dfs(String startVertex) {
        if (!adjacencyList.containsKey(startVertex)) {
            System.out.println("Vertex " + startVertex + " does not exist!");
            return;
        }

        System.out.println("=== DFS Traversal from " + startVertex + " ===");
        Set<String> visited = new HashSet<>();
        dfsRecursive(startVertex, visited);
        System.out.println();
        System.out.println("Total vertices visited: " + visited.size());
    }

    private void dfsRecursive(String vertex, Set<String> visited) {
        visited.add(vertex);
        System.out.print(vertex + " ");

        for (String neighbor : adjacencyList.get(vertex)) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    // Display the graph
    public void displayGraph() {
        if (adjacencyList.isEmpty()) {
            System.out.println("Graph is empty!");
            return;
        }

        System.out.println("=== Graph Structure ===");
        System.out.println("Total Vertices: " + vertexCount);

        for (Map.Entry<String, List<String>> entry : adjacencyList.entrySet()) {
            String vertex = entry.getKey();
            List<String> neighbors = entry.getValue();
            System.out.print(vertex + " -> ");

            if (neighbors.isEmpty()) {
                System.out.println("[]");
            } else {
                System.out.println(Arrays.toString(neighbors.toArray()));
            }
        }
    }

    // Get all vertices
    public Set<String> getVertices() {
        return new HashSet<>(adjacencyList.keySet());
    }

    // Get neighbors of a vertex
    public List<String> getNeighbors(String vertex) {
        return adjacencyList.getOrDefault(vertex, new ArrayList<>());
    }

    // Check if edge exists
    public boolean hasEdge(String from, String to) {
        if (!adjacencyList.containsKey(from)) {
            return false;
        }
        return adjacencyList.get(from).contains(to);
    }

    // Remove vertex
    public boolean removeVertex(String vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            return false;
        }

        // Remove all edges to this vertex
        for (String v : adjacencyList.keySet()) {
            adjacencyList.get(v).remove(vertex);
        }

        // Remove the vertex
        adjacencyList.remove(vertex);
        vertexCount--;
        return true;
    }

    // Remove edge
    public boolean removeEdge(String from, String to) {
        if (!adjacencyList.containsKey(from) || !adjacencyList.containsKey(to)) {
            return false;
        }

        adjacencyList.get(from).remove(to);
        adjacencyList.get(to).remove(from);
        return true;
    }

    // Get vertex count
    public int getVertexCount() {
        return vertexCount;
    }

    // Get edge count
    public int getEdgeCount() {
        int count = 0;
        for (List<String> neighbors : adjacencyList.values()) {
            count += neighbors.size();
        }
        // Since undirected, divide by 2
        return count / 2;
    }

    // Check if graph is empty
    public boolean isEmpty() {
        return adjacencyList.isEmpty();
    }

    // Clear graph
    public void clear() {
        adjacencyList.clear();
        vertexCount = 0;
    }
}