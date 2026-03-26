import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class RouteGUI {

    private Graph graph;
    private Map<String, Integer> heuristic;

    public RouteGUI() {
        graph = new Graph();

        // Graph edges
        graph.addEdge("S", "A", 10);
        graph.addEdge("S", "B", 10);
        graph.addEdge("S", "C", 15);
        graph.addEdge("A", "D", 10);
        graph.addEdge("B", "G", 10);
        graph.addEdge("B", "E", 15);
        graph.addEdge("D", "E", 10);
        graph.addEdge("E", "F", 15);
        graph.addEdge("G", "F", 10);

        // Heuristic values
        heuristic = new HashMap<>();
        heuristic.put("S", 20);
        heuristic.put("A", 15);
        heuristic.put("B", 10);
        heuristic.put("C", 18);
        heuristic.put("D", 12);
        heuristic.put("E", 8);
        heuristic.put("G", 5);
        heuristic.put("F", 0);
    }

    public void createUI() {
        JFrame frame = new JFrame("AI Route Optimizer - Best First Search");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JLabel startLabel = new JLabel("Start Node:");
        JTextField startField = new JTextField(10);

        JLabel goalLabel = new JLabel("Goal Node:");
        JTextField goalField = new JTextField(10);

        JButton findButton = new JButton("Find Route");

        JTextArea resultArea = new JTextArea(8, 30);
        resultArea.setEditable(false);

        findButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String start = startField.getText().trim().toUpperCase();
                String goal = goalField.getText().trim().toUpperCase();

                if (!heuristic.containsKey(start) || !heuristic.containsKey(goal)) {
                    resultArea.setText("Invalid nodes! Use: S, A, B, C, D, E, F, G");
                    return;
                }

                List<String> path = BestFirstSearch.search(graph, start, goal, heuristic);

                int cost = 0;
                for (int i = 0; i < path.size() - 1; i++) {
                    cost += graph.getNeighbors(path.get(i)).get(path.get(i + 1));
                }

                resultArea.setText("Path: " + path + "\nTotal Cost: " + cost);
            }
        });

        frame.add(startLabel);
        frame.add(startField);
        frame.add(goalLabel);
        frame.add(goalField);
        frame.add(findButton);
        frame.add(resultArea);

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        RouteGUI app = new RouteGUI();
        app.createUI();
    }
}