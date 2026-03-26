import java.util.*;

class BestFirstSearch {

    public static List<String> search(Graph graph, String start, String goal, Map<String, Integer> heuristic) {

        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(heuristic::get));
        Set<String> visited = new HashSet<>();
        Map<String, String> parent = new HashMap<>();

        pq.add(start);

        while (!pq.isEmpty()) {
            String current = pq.poll();

            if (current.equals(goal)) break;

            visited.add(current);

            for (String neighbor : graph.getNeighbors(current).keySet()) {
                if (!visited.contains(neighbor)) {
                    pq.add(neighbor);
                    parent.put(neighbor, current);
                }
            }
        }

        List<String> path = new ArrayList<>();
        String step = goal;

        while (step != null) {
            path.add(step);
            step = parent.get(step);
        }

        Collections.reverse(path);
        return path;
    }
}