import java.util.*;

class Graph {
    Map<String, Map<String, Integer>> adjList = new HashMap<>();

    void addEdge(String from, String to, int cost) {
        adjList.putIfAbsent(from, new HashMap<>());
        adjList.get(from).put(to, cost);
    }

    Map<String, Integer> getNeighbors(String node) {
        return adjList.getOrDefault(node, new HashMap<>());
    }
}