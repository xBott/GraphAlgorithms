package me.bottdev;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.*;

public class Graph {

    @Getter
    @RequiredArgsConstructor
    public static class Node {
        private final String name;
    }

    @Getter
    @RequiredArgsConstructor
    public static class Edge {

        private final String from;
        private final String to;
        private final int weight;

    }

    @Getter
    @RequiredArgsConstructor
    public static class DijkstraNode implements Comparable<DijkstraNode> {

        private final String name;
        private final int distance;

        @Override
        public int compareTo(DijkstraNode other) {
            return Integer.compare(distance, other.getDistance());
        }
    }

    private final HashMap<String, Node> nodes = new HashMap<>();
    private final List<Edge> edges = new ArrayList<>();

    public void addNode(String name) {
        nodes.put(name, new Node(name));
    }

    private Optional<Node> getNode(String name) {
        return Optional.of(nodes.get(name));
    }

    public void addEdge(String from, String to, int weight) {
        edges.add(new Edge(from, to, weight));
    }

    public List<DijkstraNode> getDijkstraNeighbours(String name) {
        List<DijkstraNode> neighbours = new ArrayList<>();
        for (Edge edge : edges) {
            if (edge.getFrom().equals(name)) {
                neighbours.add(new DijkstraNode(edge.getTo(), edge.getWeight()));
            } else if (edge.getTo().equals(name)) {
                neighbours.add(new DijkstraNode(edge.getFrom(), edge.getWeight()));
            }
        }
        return neighbours;
    }

    public List<String> dijkstra(String from, String to) {

        List<String> result = new ArrayList<>();

        PriorityQueue<DijkstraNode> queue = new PriorityQueue<>();
        HashMap<String, Integer> distances = new HashMap<>();
        HashMap<String, String> parents = new HashMap<>();

        HashMap<String, Boolean> visited = new HashMap<>();

        nodes.values().forEach(node -> {
            int distance = node.getName().equals(from) ? 0 : Integer.MAX_VALUE;
            queue.add(new DijkstraNode(node.getName(), distance));
            distances.put(node.getName(), distance);
            parents.put(node.getName(), null);
        });

        while (!queue.isEmpty()) {

            DijkstraNode fromNode = queue.poll();
            String fromName = fromNode.getName();

            if (visited.containsKey(fromName)) continue;
            visited.put(fromName, true);

            int fromDistance = distances.get(fromName);

            getDijkstraNeighbours(fromName).stream()
                .filter(toNode -> !visited.containsKey(toNode.getName()))
                .forEach(toNode -> {

                    String toName = toNode.getName();
                    int weight = toNode.getDistance();

                    int newDistance = fromDistance + weight;
                    int toDistance = distances.get(toName);

                    if (newDistance < toDistance) {
                        queue.add(new DijkstraNode(toName, newDistance));
                        distances.put(toName, newDistance);
                        parents.put(toName, fromName);
                    }

                });

        }

        String currentName = to;
        while (parents.containsKey(currentName)) {
            result.add(currentName);
            currentName = parents.get(currentName);
        }

        return result.reversed();

    }

}
