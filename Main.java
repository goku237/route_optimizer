import java.util.*;

public class Main {
    public static void main(String[] args) {

        Graph graph = new Graph();

        graph.addEdge("S", "A", 10);
        graph.addEdge("S", "B", 10);
        graph.addEdge("S", "C", 15);
        graph.addEdge("A", "D", 10);
        graph.addEdge("B", "G", 10);
        graph.addEdge("B", "E", 15);
        graph.addEdge("D", "E", 10);
        graph.addEdge("E", "F", 15);
        graph.addEdge("G", "F", 10);

        Map<String, Integer> heuristic = new HashMap<>();
        heuristic.put("S", 20);
        heuristic.put("A", 15);
        heuristic.put("B", 10);
        heuristic.put("C", 18);
        heuristic.put("D", 12);
        heuristic.put("E", 8);
        heuristic.put("G", 5);
        heuristic.put("F", 0);

        List<String> path = BestFirstSearch.search(graph, "S", "F", heuristic);

        System.out.println("Shortest Path: " + path);

        int cost = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            cost += graph.getNeighbors(path.get(i)).get(path.get(i + 1));
        }

        System.out.println("Total Cost: " + cost);
    }
}