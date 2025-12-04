package me.bottdev;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        Graph graph = new Graph();
        graph.addNode("a");
        graph.addNode("b");
        graph.addNode("c");
        graph.addNode("d");
        graph.addNode("e");
        graph.addNode("f");
        graph.addNode("g");
        graph.addNode("h");
        graph.addNode("m");
        graph.addNode("l");

        graph.addEdge("a", "b", 2);
        graph.addEdge("a", "d", 7);
        graph.addEdge("b", "d", 6);
        graph.addEdge("b", "c", 1);
        graph.addEdge("b", "e", 3);
        graph.addEdge("b", "g", 4);
        graph.addEdge("c", "e", 1);
        graph.addEdge("c", "f", 5);
        graph.addEdge("d", "h", 2);
        graph.addEdge("e", "g", 3);
        graph.addEdge("e", "f", 2);
        graph.addEdge("f", "m", 11);
        graph.addEdge("g", "h", 5);
        graph.addEdge("g", "m", 7);
        graph.addEdge("h", "l", 10);
        graph.addEdge("m", "l", 3);

        List<String> path = graph.dijkstra("c", "l");
        path.forEach(System.out::println);

    }

}